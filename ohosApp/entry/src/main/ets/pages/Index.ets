import { ErrorReason, KRRecord, Kuikly, KuiklyRenderBaseView } from '@kuikly-open/render';
import router from '@ohos.router';
import hilog from '@ohos.hilog';
import { KuiklyViewDelegate } from '../kuikly/KuiklyViewDelegate';
import globalNativeManager from '../kuikly/MyNativeManager';

const DEFAULT_PAGE = 'home';
const HILOG_DOMAIN = 0x0000;
const HILOG_TAG = 'Index';

interface PagerRouteResult {
  name: string;
  data: KRRecord;
}

function emptyPagerData(): KRRecord {
  return new Object() as KRRecord;
}

function isPlainRecord(value: Object | undefined | null): boolean {
  return value !== undefined && value !== null && typeof value === 'object' && !Array.isArray(value);
}

function resolvePagerFromRouter(): PagerRouteResult {
  let name = DEFAULT_PAGE;
  let data: KRRecord = emptyPagerData();
  try {
    const raw = router.getParams() as Record<string, Object> | undefined;
    if (raw !== undefined && raw !== null) {
      const n = raw['pageName'];
      if (typeof n === 'string') {
        const trimmed = n.trim();
        // 「??」无法排除空字符串；非法 pageName 会导致 Kuikly 异常或界面异常
        if (trimmed.length > 0 && trimmed.length <= 128 && /^[\w-]+$/.test(trimmed)) {
          name = trimmed;
        }
      }
      const d = raw['pageData'];
      if (isPlainRecord(d)) {
        data = d as KRRecord;
      }
    }
  } catch (e) {
    hilog.warn(HILOG_DOMAIN, HILOG_TAG, 'getParams failed, use default. %{public}s', String(e));
  }
  const out: PagerRouteResult = { name: name, data: data };
  return out;
}

@Entry
@Component
struct Index {
  kuiklyViewDelegate = new KuiklyViewDelegate();
  @State pageName: string = DEFAULT_PAGE;
  @State pageData: KRRecord = emptyPagerData();
  @State exception?: string = "";

  aboutToAppear() {
    AppStorage.setOrCreate<UIContext>("context", this.getUIContext());

    const resolved = resolvePagerFromRouter();
    this.pageName = resolved.name;
    this.pageData = resolved.data;
  }

  build() {
    Stack() {
      Kuikly({
        pagerName: this.pageName,
        pagerData: this.pageData,
        delegate: this.kuiklyViewDelegate,
        nativeManager: globalNativeManager,
        onRenderException: (exception: Error, reason: ErrorReason) => {
          hilog.error(HILOG_DOMAIN, HILOG_TAG, 'Kuikly render: %{public}s / %{public}s',
            String(exception?.name ?? ''), String(exception?.message ?? ''));
          this.exception = '页面渲染失败，请确认已重新编译安装（含 shared 的 libshared.so 与 HAP）。\n' +
            String(exception?.message ?? '');
        },
      })
      if (this.exception) {
        Text(this.exception)
          .fontSize(14)
          .fontColor(0xFF333333)
          .padding(16)
      }
    }
    .width('100%')
    .height('100%')
    .expandSafeArea([SafeAreaType.KEYBOARD])
  }

  onPageShow(): void {
    this.kuiklyViewDelegate.pageDidAppear();
  }

  onPageHide(): void {
    this.kuiklyViewDelegate.pageDidDisappear();
  }
}
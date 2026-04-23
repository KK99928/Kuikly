import router from '@ohos.router';

const FALLBACK_VIDEO =
  'https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4';

@Entry
@Component
struct VideoPlay {
  @State videoUrl: string = '';

  aboutToAppear(): void {
    this.videoUrl = this.resolveVideoUrl();
  }

  private resolveVideoUrl(): string {
    try {
      const p = router.getParams() as Record<string, Object> | undefined;
      if (p !== undefined && p !== null) {
        const u = p['videoUrl'];
        if (typeof u === 'string' && u.trim().length > 0) {
          return u.trim();
        }
      }
    } catch (_e) {
    }
    return FALLBACK_VIDEO;
  }

  build() {
    Column() {
      Row() {
        Text('返回')
          .fontSize(16)
          .fontColor(0xFF333333)
          .padding({
            left: 16,
            right: 16,
            top: 12,
            bottom: 12
          })
          .onClick((): void => {
            router.back();
          })
        Text('视频播放')
          .fontSize(18)
          .fontWeight(FontWeight.Medium)
          .layoutWeight(1)
          .textAlign(TextAlign.Center)
      }
      .width('100%')
      .height(52)
      .backgroundColor(0xFFFFFFFF)

      Video({ src: this.videoUrl })
        .width('100%')
        .layoutWeight(1)
        .controls(true)
        .autoPlay(true)
        .objectFit(ImageFit.Contain)
    }
    .width('100%')
    .height('100%')
    .backgroundColor(0xFF000000)
  }
}

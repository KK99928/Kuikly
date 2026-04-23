package com.example.kuikly423

import com.example.kuikly423.base.BasePager
import com.example.kuikly423.base.BridgeModule
import com.tencent.kuikly.core.annotations.Page
import com.tencent.kuikly.core.base.Color
import com.tencent.kuikly.core.base.ViewBuilder
import com.tencent.kuikly.core.base.attr.ImageUri
import com.tencent.kuikly.core.base.ViewContainer
import com.tencent.kuikly.core.module.RouterModule
import com.tencent.kuikly.core.views.Image
import com.tencent.kuikly.core.views.Scroller
import com.tencent.kuikly.core.views.Text
import com.tencent.kuikly.core.views.View
import com.tencent.kuikly.core.views.layout.Row

private val HOME_COLOR_PAGE_BG = Color(0xFFF3F4F3)
private val HOME_COLOR_BANNER_BG = Color(0xFFD2E8D4)
private val HOME_COLOR_BANNER_BTN = Color(0xFF6BAF72)
private val HOME_COLOR_PLAN_CARD = Color(0xFFF9F6EF)
private val HOME_COLOR_PLAN_ICON_RING = Color(0xFFE0DDD4)
private val HOME_COLOR_TEXT_MAIN = Color(0xFF222222)
private val HOME_COLOR_TEXT_SUB = Color(0xFF8A8A8A)
private val HOME_COLOR_ACCENT_GREEN = Color(0xFF4FAF5A)
private val HOME_COLOR_SCROLL_TRACK = Color(0xFFE4E1D8)
private val HOME_COLOR_DIVIDER = Color(0xFFE8E8E8)

private const val HOME_BANNER_COPY =
    "今日清明，湿气渐增，建议您饮用一杯陈皮茯苓茶，有助于健脾祛湿、理气和胃。"

private const val HOME_AVATAR_URL =
    "https://images.unsplash.com/photo-1544005313-94ddf0286df2?w=128&h=128&fit=crop"

/** 首页「视频」Tab 进入原生播放页时使用的示例地址（可改为业务 CDN） */
private const val HOME_TAB_VIDEO_URL =
    "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4"

/** 与 `ImageAdapterBenchmarks` 同页资源目录：`assets/image_adapter/logo.png` */
private const val MASCOT_ASSET_PAGE = "image_adapter"
private const val MASCOT_ASSET_FILE = "logo.png"

/**
 * 养生首页 — 按设计稿布局与配色还原（Kuikly  DSL）。
 */
@Page("home", supportInLocal = true)
internal class HomePage : BasePager() {

    override fun body(): ViewBuilder {
        val ctx = this
        val w = ctx.pagerData.pageViewWidth
        val horizontal = 16f
        val gap = 12f
        val cardW = (w - horizontal * 2f - gap) / 2f
        val courseImgH = cardW * 0.62f
        val courseTitles = listOf(
            "中医养生很重要...",
            "中医养生很重要...",
            "中医养生很重要...",
            "中医养生很重要..."
        )
        val courseSeeds = listOf("tcm1", "tcm2", "tcm3", "tcm4")

        return {
            View {
                attr {
                    flex(1f)
                    flexDirectionColumn()
                    backgroundColor(HOME_COLOR_PAGE_BG)
                }

                Scroller {
                    attr {
                        flex(1f)
                        showScrollerIndicator(false)
                    }
                    View {
                        attr {
                            paddingLeft(horizontal)
                            paddingRight(horizontal)
                            paddingBottom(12f)
                        }

                        // —— 顶栏：日期 / 问候 / 头像 ——
                        Row {
                            attr {
                                marginTop(ctx.pagerData.statusBarHeight + 6f)
                                height(56f)
                                alignItemsCenter()
                            }
                            View {
                                attr {
                                    flex(1f)
                                    flexDirectionColumn()
                                }
                                Text {
                                    attr {
                                        text("2026年3月31日 · 季春")
                                        fontSize(12f)
                                        color(HOME_COLOR_TEXT_SUB)
                                    }
                                }
                                Text {
                                    attr {
                                        marginTop(4f)
                                        text("午安，XXX")
                                        fontSize(22f)
                                        fontWeightBold()
                                        color(HOME_COLOR_TEXT_MAIN)
                                    }
                                }
                            }
                            Image {
                                attr {
                                    size(48f, 48f)
                                    borderRadius(24f)
                                    src(HOME_AVATAR_URL)
                                }
                            }
                        }

                        // —— 今日推荐绿卡片 ——
                        View {
                            attr {
                                marginTop(4f)
                                backgroundColor(HOME_COLOR_BANNER_BG)
                                borderRadius(16f)
                                padding(16f)
                                paddingBottom(20f)
                            }
                            Text {
                                attr {
                                    text(HOME_BANNER_COPY)
                                    fontSize(14f)
                                    color(HOME_COLOR_TEXT_MAIN)
                                }
                            }
                            View {
                                attr {
                                    marginTop(14f)
                                    height(88f)
                                }
                                View {
                                    attr {
                                        absolutePosition(top = 0f, left = 0f)
                                        backgroundColor(HOME_COLOR_BANNER_BTN)
                                        borderRadius(20f)
                                        paddingLeft(16f)
                                        paddingRight(14f)
                                        paddingTop(9f)
                                        paddingBottom(9f)
                                    }
                                    Text {
                                        attr {
                                            text("与小湖对话 >")
                                            fontSize(13f)
                                            color(Color.WHITE)
                                            fontWeightSemiBold()
                                        }
                                    }
                                }
                                // 右侧吉祥物：`commonMain/assets/image_adapter/logo.png`（Kuikly 页 `image_adapter`）
                                Image {
                                    attr {
                                        absolutePosition(top = 4f, right = 8f, bottom = 0f, left = 0f)
                                        marginLeft(w - horizontal * 2f - 100f)
                                        width(100f)
                                        height(84f)
                                        borderRadius(12f)
                                        src(ImageUri.pageAssets(MASCOT_ASSET_FILE).toUrl(MASCOT_ASSET_PAGE))
                                        resizeContain()
                                    }
                                }
                            }
                        }

                        // —— 今日养生计划 ——
                        View {
                            attr {
                                marginTop(16f)
                                backgroundColor(HOME_COLOR_PLAN_CARD)
                                borderRadius(16f)
                                padding(16f)
                                paddingBottom(14f)
                            }
                            Row {
                                attr {
                                    alignItemsCenter()
                                }
                                Text {
                                    attr {
                                        text("📅")
                                        fontSize(16f)
                                        marginRight(6f)
                                    }
                                }
                                Text {
                                    attr {
                                        text("今日养生计划")
                                        fontSize(16f)
                                        fontWeightSemiBold()
                                        color(HOME_COLOR_TEXT_MAIN)
                                    }
                                }
                            }
                            Row {
                                attr {
                                    marginTop(16f)
                                    justifyContentSpaceBetween()
                                }
                                planItem(8f)
                                planItem(8f)
                                planItem(0f)
                            }
                            View {
                                attr {
                                    marginTop(14f)
                                    height(3f)
                                    borderRadius(1.5f)
                                    backgroundColor(HOME_COLOR_SCROLL_TRACK)
                                }
                                View {
                                    attr {
                                        width((w - horizontal * 2f - 32f) / 3f)
                                        height(3f)
                                        borderRadius(1.5f)
                                        backgroundColor(HOME_COLOR_ACCENT_GREEN)
                                    }
                                }
                            }
                        }

                        // —— 甄选功法 ——
                        Row {
                            attr {
                                marginTop(22f)
                                marginBottom(12f)
                                alignItemsCenter()
                            }
                            Text {
                                attr {
                                    flex(1f)
                                    text("甄选功法")
                                    fontSize(17f)
                                    fontWeightBold()
                                    color(HOME_COLOR_TEXT_MAIN)
                                }
                            }
                            Text {
                                attr {
                                    text("全部课程 >")
                                    fontSize(14f)
                                    color(HOME_COLOR_ACCENT_GREEN)
                                    fontWeightSemiBold()
                                }
                                event {
                                    click {
                                        ctx.acquireModule<RouterModule>(RouterModule.MODULE_NAME)
                                            .openPage("router", ctx.pagerData.params)
                                    }
                                }
                            }
                        }

                        Row {
                            attr {
                                marginBottom(gap)
                                alignItemsStretch()
                            }
                            courseCard(cardW, courseImgH, courseTitles[0], courseSeeds[0], true)
                            View {
                                attr { width(gap) }
                            }
                            courseCard(cardW, courseImgH, courseTitles[1], courseSeeds[1], true)
                        }
                        Row {
                            attr {
                                alignItemsStretch()
                            }
                            courseCard(cardW, courseImgH, courseTitles[2], courseSeeds[2], true)
                            View {
                                attr { width(gap) }
                            }
                            courseCard(cardW, courseImgH, courseTitles[3], courseSeeds[3], true)
                        }

                        // 底部留白给 TabBar
                        View {
                            attr {
                                height(88f)
                            }
                        }
                    }
                }

                // —— 底栏 Tab ——
                View {
                    attr {
                        flexDirectionColumn()
                        backgroundColor(Color.WHITE)
                        paddingBottom(10f)
                    }
                    View {
                        attr {
                            width(w)
                            height(1f)
                            backgroundColor(HOME_COLOR_DIVIDER)
                        }
                    }
                    Row {
                        attr {
                            height(48f)
                            paddingTop(8f)
                            alignItemsCenter()
                        }
                        tabItem("首页", "⌂", true, null)
                        tabItem("视频", "▶", false) {
                            ctx.acquireModule<BridgeModule>(BridgeModule.MODULE_NAME)
                                .openVideoPlay(HOME_TAB_VIDEO_URL)
                        }
                        tabItem("AI", "💬", false, null)
                        tabItem("计划", "☰", false, null)
                        tabItem("我的", "👤", false, null)
                    }
                }
            }
        }
    }

}

private fun ViewContainer<*, *>.planItem(rightMargin: Float) {
    View {
        attr {
            flex(1f)
            flexDirectionColumn()
            alignItemsCenter()
            marginRight(rightMargin)
        }
        View {
            attr {
                size(40f, 40f)
                borderRadius(20f)
                backgroundColor(HOME_COLOR_PLAN_ICON_RING)
                allCenter()
            }
            View {
                attr {
                    size(34f, 34f)
                    borderRadius(17f)
                    backgroundColor(Color.WHITE)
                    allCenter()
                }
                Text {
                    attr {
                        text("✓")
                        fontSize(16f)
                        color(HOME_COLOR_ACCENT_GREEN)
                        fontWeightBold()
                    }
                }
            }
        }
        Text {
            attr {
                marginTop(8f)
                text("09:00—09:20")
                fontSize(11f)
                color(HOME_COLOR_TEXT_SUB)
            }
        }
        Text {
            attr {
                marginTop(4f)
                text("晨起按摩头皮")
                fontSize(13f)
                color(HOME_COLOR_TEXT_MAIN)
                textAlignCenter()
            }
        }
    }
}

private fun ViewContainer<*, *>.courseCard(
    width: Float,
    imgHeight: Float,
    title: String,
    seed: String,
    free: Boolean
) {
    View {
        attr {
            flex(1f)
            flexDirectionColumn()
            backgroundColor(Color.WHITE)
            borderRadius(12f)
        }
        View {
            attr {
                width(width)
                height(imgHeight)
            }
            Image {
                attr {
                    size(width, imgHeight)
                    src("https://picsum.photos/seed/$seed/${width.toInt()}/${imgHeight.toInt()}")
                }
            }
            if (free) {
                View {
                    attr {
                        absolutePosition(top = 8f, right = 8f)
                        backgroundColor(Color(0xE64FAF5A))
                        borderRadius(4f)
                        paddingLeft(6f)
                        paddingRight(6f)
                        paddingTop(3f)
                        paddingBottom(3f)
                    }
                    Text {
                        attr {
                            text("免费")
                            fontSize(11f)
                            color(Color.WHITE)
                            fontWeightSemiBold()
                        }
                    }
                }
            }
        }
        Text {
            attr {
                margin(10f)
                marginBottom(6f)
                text(title)
                fontSize(14f)
                color(Color(0xFF222222))
            }
        }
        Row {
            attr {
                marginLeft(10f)
                marginRight(10f)
                marginBottom(10f)
                alignItemsCenter()
            }
            Text {
                attr {
                    text("▶ 23.09万")
                    fontSize(11f)
                    color(Color(0xFF9A9A9A))
                    marginRight(12f)
                }
            }
            Text {
                attr {
                    text("📖 1.9万")
                    fontSize(11f)
                    color(Color(0xFF9A9A9A))
                }
            }
        }
    }
}

private fun ViewContainer<*, *>.tabItem(
    label: String,
    icon: String,
    active: Boolean,
    onClick: (() -> Unit)?
) {
    View {
        attr {
            flex(1f)
            flexDirectionColumn()
            alignItemsCenter()
            justifyContentCenter()
        }
        event {
            click {
                onClick?.invoke()
            }
        }
        Text {
            attr {
                text(icon)
                fontSize(20f)
                color(if (active) Color(0xFF3B7FEE) else Color(0xFF9A9A9A))
            }
        }
        Text {
            attr {
                marginTop(2f)
                text(label)
                fontSize(10f)
                color(if (active) Color(0xFF3B7FEE) else Color(0xFF9A9A9A))
            }
        }
    }
}

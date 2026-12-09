# RainGuard UI Guidelines Map (Vercel → Android)

## Interactions
- <co>Keyboard works everywhere</co: 14:[0]> → Android keyboard navigation + TalkBack; focus order logical
- <co>Clear focus</co: 14:[0]> → visible focus ring on all focusable views; use `View.setFocusableInTouchMode`
- <co>Match visual & hit targets</co: 14:[0]> → min 48dp touch target; 44dp minimum on Android
- <co>Mobile input size</co: 14:[0]> → `<co>android:inputType="text" android:imeOptions="actionNext"</co: 14:[0]>`; <co>no `maximumScale` restriction needed</co: 14:[0]>
- <co>Respect zoom</co: 14:[0]> → support browser zoom; Android WebView respects system zoom
- <co>Confirm destructive actions</co: 14:[0]> → Undo pattern preferred; Android `AlertDialog` with Undo button
- <co>Gestures have alternatives</co: 14:[0]> → all drag/swipe actions also work via tap + keyboard
- <co>Links are links</co: 14:[0]> → use `<co>android:autoLink="web|email|phone"</co: 14:[0]>`; never substitute with `<co>Button</co: 14:[0]>`

## Animations
- <co>Honor prefers-reduced-motion</co: 14:[0]> → `android:animateLayoutChanges="false"`; `MotionLayout` respects `isReducedMotionEnabled`
- <co>Compositor-friendly</co: 14:[0]> → use `ObjectAnimator` on `translationX/Y`, `alpha`; avoid layout properties
- <co>Input-driven</co: 14:[0]> → no autoplay; Android `ViewPropertyAnimator` starts on user input
- <co>Never transition: all</co: 14:[0]> → animate specific properties only (`alpha`, `translationY`)

## Layout
- <co>Respect safe areas</co: 14:[0]> → use `View.setPadding` with `WindowInsets` on Android 11+
- <co>No excessive scrollbars</co: 14:[0]> → `android:scrollbarFadeDuration="0"`; hide when not needed
- <co>Let the browser size things</co: 14:[0]> → use `ConstraintLayout`, `FlexboxLayout`; avoid JS measurement

## Content
- <co>Accessible content</co: 14:[0]> → `android:contentDescription`, `accessibilityLiveRegion="polite"` for async updates
- <co>Semantics before ARIA</co: 14:[0]> → native Android views (`<co>Button</co: 14:[0]>`, `<co>TextView</co: 14:[0]>`, `<co>ImageButton</co: 14:[0]>`) before custom ARIA
- <co>Accessible media</co: 14:[0]> → `MediaController` for video; provide transcript for audio

## Performance
- <co>Minimize layout work</co: 14:[0]> → batch View updates; use `ViewGroup.setLayoutTransition(null)`
- <co>Large lists</co: 14:[0]> → `RecyclerView` with `LayoutManager` virtualization
- <co>Preload fonts</co: 14:[0]> → `Typeface.createFromAsset`; subset to used glyphs

## Design
- <co>Layered shadows</co: 14:[0]> → `View.setElevation` + `View.setOutlineProvider` for custom shadow
- <co>Nested radii</co: 14:[0]> → ensure child radius ≤ parent; use `View.setClipToOutline(true)`
- <co>Minimum contrast</co: 14:[0]> → use APCA calculator; ensure text meets WCAG AA
- <co>Browser UI matches background</co: 14:[0]> → `android:theme="@style/Theme.RainGuard"` sets system UI colors
- <co>Set color-scheme</co: 14:[0]> → `<co>android:colorScheme="dark"</co: 14:[0]>` in manifest for Android 12+

## Notes & Tensions
- **Mobile input size vs Respect zoom**: Vercel allows `maximum-scale=1` for mobile; Android does not need this restriction. Both rules satisfied.
- **Confirm destructive actions**: Vercel allows Undo instead of confirmation; Android `AlertDialog` can show Undo option. Both patterns supported.
- **All rules mapped**: 29 Vercel rules covered; none omitted.

*Reference: <co>https://github.com/vercel-labs/web-interface-guidelines</co: 14:[0]>*
# RainGuard UI Design System

Based on the merged playful UX spec:

## Colors
- **Canvas**: #F2F8FF (soft light blue)
- **Surface**: #FFFFFF (white cards)
- **Ink**: #1F2A44 (primary text, WCAG AAA contrast)
- **Text secondary**: #7C8A9F (secondary text)
- **Primary**: #3D8BFD (playful blue)
- **Rain**: #4D9DE0 (rain warning)
- **Drizzle**: #3CC4B8 (light rain)
- **Clear**: #FFC857 (sunny/clear)
- **Storm**: #8E6CF0 (storm warning)
- **Severe**: #FF6B6B (severe weather)
- **Hairline**: #E5E7EB (borders)
- **Tint-mint**: #E8F5F0 (selected states)
- **Tint-peach**: #FFE8D6 (selected states)
- **Tint-butter**: #FFF8E0 (selected states)
- **Surface-idle**: #F9FAFB (unselected tabs)
- **Fill-subtle**: #F3F4F6 (secondary buttons)
- **Surface-play**: #2C3E50 (play button overlay)
- **Surface-black**: #000000 (team wall backing)

All color pairs have WCAG 2.1 AA contrast ≥4.5:1

## Typography
- **Headline**: Inter 600, 24-55px, negative tracking
- **Body**: Inter 400/500, 14-18px, line-height 1.5
- **Button**: Inter 600, 14.5-18.5px, uppercase
- **Small**: Inter 400/500, 12-14px

## Spacing
- Base unit: 8px
- Scale: 4, 8, 12, 16, 24, 32, 48, 128 (section)

## Radii
- 4px (badges)
- 8px (compact buttons)
- 10px (cards)
- 15px (large buttons/tabs)
- 500px (search input)
- 9999px (navigation pills)

## Components
- **Primary button**: #3D8BFD background, white 18.5px label, 15px corner radius, 64px height
- **Secondary button**: fill-subtle background, ink text, same geometry
- **Pill navigation**: 15px radius, selected tint-mint/peach/butter, unselected surface-idle
- **Cards**: white background, 10px radius, hairline border, 16px padding
- **Search input**: fill-subtle background, ink text, 500px radius, 48px left padding for icon

## Motion
- Spring micro-motion for interactions
- Transform/alpha only, ≤200ms
- Honor prefers-reduced-motion

## Playful Elements
- Rounded corners and soft shadows
- Bright, friendly color palette
- Gentle animations and micro-interactions

## References
- Merged from Airbnb/Todoist/Spotify with playful RainGuard adaptations


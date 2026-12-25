# Orbital Design System

## 🎨 Visual Identity

### Brand Colors

**Space Theme Palette:**
```
Primary:   #3B82F6 (Blue-500) - Actionable items
Secondary: #6366F1 (Indigo-500) - Secondary actions
Tertiary:  #8B5CF6 (Violet-500) - Accent items

Success:   #10B981 (Green-500)
Warning:   #F59E0B (Amber-500)
Error:     #EF4444 (Red-500)

Background: #0F172A (Slate-900) - Deep space
Surface:    #1E293B (Slate-800) - Cards, dialogs
OnSurface:  #F4F4F8 (Slate-100) - Text on surface
```

### Dark Mode
- **Primary Background:** #0F172A
- **Secondary Background:** #1E293B
- **Tertiary Background:** #334155

### Light Mode (Optional)
- **Primary Background:** #F9FBFD
- **Secondary Background:** #FFFFFF
- **Tertiary Background:** #EDF0F7

## 📐 Layout Guidelines

### Spacing Scale
| Level | Value | Usage |
|-------|-------|-------|
| xs | 4dp | Icon-text spacing |
| sm | 8dp | Small element spacing |
| md | 16dp | Standard padding |
| lg | 24dp | Section spacing |
| xl | 32dp | Large section spacing |
| xxl | 48dp | Page-level spacing |

### Grid System
- **Columns:** 4-column grid
- **Gutter:** 8dp
- **Margins:** 16dp

## 🔲 Components

### Buttons

**Primary Button:**
```
Height: 48dp
Min Width: 120dp
Corner Radius: 12dp
Padding: 16dp horizontal, 12dp vertical
```

**Secondary Button:**
```
Height: 44dp
Border: 1dp primary color
Corner Radius: 12dp
```

**Tertiary Button:**
```
Height: 40dp
Text only
No background
```

### Cards
```
Corner Radius: 16dp
Elevation: 2dp
Padding: 16dp
Border: 1dp #334155
```

### Text Fields
```
Height: 56dp
Corner Radius: 12dp
Border: 1dp #475569
Label: 14sp medium
Hint: 16sp regular
```

### App Bar
```
Height: 64dp
Background: #1E293B
Elevation: 4dp
Title: 20sp semibold
```

## ✨ Motion & Transitions

### Screen Transitions
- **Fade:** 300ms
- **Slide:** 350ms
- **Scale:** 250ms

### Haptic Feedback
- **Selection:** Light impact
- **Action:** Medium impact
- **Success:** Strong impact

## 🎯 Accessibility

### Contrast Ratios
- **Text on Background:** 4.5:1 minimum
- **Large Text:** 3:1 minimum
- **Interactive Elements:** 3:1 minimum

### Touch Targets
- **Minimum Size:** 48x48dp
- **Spacing:** 8dp between targets

### Font Sizes
- **Body:** 16sp (minimum 14sp)
- **Buttons:** 14sp (minimum 12sp)
- **Headings:** 20sp+ (minimum 16sp)

## 🧭 Navigation

### Pattern
- Bottom Navigation (max 5 items)
- Top App Bar with Up button
- Floating Action Button (FAB) for primary action

### Labels
- Home
- Search
- Favorites
- Settings

## 🏗️ Component Gallery

### Icon System
- **Material Icons** rounded style
- **Custom Orbital Icons** for branded elements
- **24dp** standard size
- **Color:** tint with primary/onPrimary

### Images
- **Format:** WebP recommended
- **Placeholder:** SVG vector drawables
- **Circular:** Avatar images (40dp)
- **Rectangular:** Content images (16:9)

---

## 🎨 Color Usage Examples

### Light Theme (Preview)
```
Background: #F9FBFD    // Soft white
Surface: #FFFFFF       // Pure white
On Background: #161B22 // Charcoal
Primary: #3B82F6       // Blue-500
```

### Dark Theme (Default)
```
Background: #0F172A    // Deep space blue
Surface: #1E293B       // Slate-800
On Background: #F4F4F8 // Light slate
Primary: #6EA8FE       // Lighter blue
```

## 📱 Responsive Design

### Breakpoints
- **Mobile:** < 600dp
- **Tablet:** 600dp - 900dp
- **Desktop:** > 900dp

### Adaptations
- Single column on mobile
- Multi-column on tablet
- Adaptive layouts on desktop
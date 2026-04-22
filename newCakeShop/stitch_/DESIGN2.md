---
name: Artisanal Pâtisserie Design System
colors:
  surface: '#fcf9f2'
  surface-dim: '#dcdad3'
  surface-bright: '#fcf9f2'
  surface-container-lowest: '#ffffff'
  surface-container-low: '#f6f3ec'
  surface-container: '#f1eee7'
  surface-container-high: '#ebe8e1'
  surface-container-highest: '#e5e2db'
  on-surface: '#1c1c18'
  on-surface-variant: '#50453b'
  inverse-surface: '#31312c'
  inverse-on-surface: '#f3f0e9'
  outline: '#82756a'
  outline-variant: '#d4c4b7'
  surface-tint: '#7d562d'
  primary: '#7d562d'
  on-primary: '#ffffff'
  primary-container: '#d4a373'
  on-primary-container: '#5b3912'
  inverse-primary: '#f0bd8b'
  secondary: '#5e5e5c'
  on-secondary: '#ffffff'
  secondary-container: '#e1dfdc'
  on-secondary-container: '#636360'
  tertiary: '#5f5e5e'
  on-tertiary: '#ffffff'
  tertiary-container: '#aeacac'
  on-tertiary-container: '#414040'
  error: '#ba1a1a'
  on-error: '#ffffff'
  error-container: '#ffdad6'
  on-error-container: '#93000a'
  primary-fixed: '#ffdcbd'
  primary-fixed-dim: '#f0bd8b'
  on-primary-fixed: '#2c1600'
  on-primary-fixed-variant: '#623f18'
  secondary-fixed: '#e4e2de'
  secondary-fixed-dim: '#c8c6c3'
  on-secondary-fixed: '#1b1c1a'
  on-secondary-fixed-variant: '#474744'
  tertiary-fixed: '#e4e2e1'
  tertiary-fixed-dim: '#c8c6c6'
  on-tertiary-fixed: '#1b1c1c'
  on-tertiary-fixed-variant: '#474747'
  background: '#fcf9f2'
  on-background: '#1c1c18'
  surface-variant: '#e5e2db'
typography:
  display-lg:
    fontFamily: Noto Serif
    fontSize: 48px
    fontWeight: '400'
    lineHeight: '1.2'
    letterSpacing: -0.02em
  headline-md:
    fontFamily: Noto Serif
    fontSize: 32px
    fontWeight: '400'
    lineHeight: '1.3'
  headline-sm:
    fontFamily: Noto Serif
    fontSize: 24px
    fontWeight: '500'
    lineHeight: '1.4'
  body-lg:
    fontFamily: Work Sans
    fontSize: 18px
    fontWeight: '400'
    lineHeight: '1.8'
  body-md:
    fontFamily: Work Sans
    fontSize: 16px
    fontWeight: '400'
    lineHeight: '1.6'
  label-sm:
    fontFamily: Work Sans
    fontSize: 12px
    fontWeight: '500'
    lineHeight: '1.2'
    letterSpacing: 0.1em
rounded:
  sm: 0.125rem
  DEFAULT: 0.25rem
  md: 0.375rem
  lg: 0.5rem
  xl: 0.75rem
  full: 9999px
spacing:
  unit: 8px
  container-max: 1200px
  gutter: 32px
  margin-edge: 64px
  section-padding: 128px
---

## Brand & Style

This design system is anchored in a **Minimalist and Editorial** aesthetic, designed to evoke the sensory experience of a high-end cake boutique. The visual language prioritizes "negative space" as a functional element, allowing high-resolution product photography to serve as the primary visual driver.

The brand personality is sophisticated, calm, and intentional. It targets a discerning audience that values craftsmanship over mass production. By utilizing fine lines (hairlines) and a restrained palette, the UI creates an atmosphere of "quiet luxury," ensuring that the interface never competes with the artistry of the confections.

## Colors

The palette is centered on a "Cream-on-Cream" layering technique to create warmth without the starkness of pure white.

*   **Primary (Muted Dusty Rose/Mocha):** Used sparingly for calls to action, active states, and highlighting key ingredients.
*   **Secondary (Cream White):** The foundational canvas for all pages, providing a soft, paper-like quality.
*   **Tertiary (Deep Charcoal):** Reserved exclusively for typography and fine iconography to maintain high legibility and a classic editorial feel.
*   **Neutral:** A slightly deeper shade of cream used for subtle backgrounds, dividers, and disabled states to maintain the monochromatic harmony.

## Typography

This design system utilizes a classic pairing to bridge tradition and modernity. 

*   **Headings:** **Noto Serif** (Simplified Chinese compatible) provides an elegant, literary feel. For Chinese characters, the weight should remain regular to medium to prevent the complex strokes from feeling too heavy.
*   **Body & UI:** **Work Sans** offers a clean, architectural contrast. 
*   **Typesetting:** Large line-heights (1.6 to 1.8) are mandatory for body text to improve readability and reinforce the "spacious" brand feel. Labels should use increased letter spacing to create a premium, "gallery-style" annotation effect.

## Layout & Spacing

The layout follows a **Fixed Grid** model with generous margins to create a sense of exclusivity.

*   **Grid:** A 12-column grid with wide 32px gutters.
*   **Rhythm:** Vertical spacing is intentionally oversized. Sections should be separated by at least 128px to allow the "breathability" required by the minimalist aesthetic.
*   **Alignment:** Mixed alignment—centered headlines for emotional storytelling sections and left-aligned text for functional commerce areas (product details, checkout).

## Elevation & Depth

To maintain a high-end feel, depth is conveyed through **Ambient Shadows** and **Tonal Layers** rather than heavy 3D effects.

*   **Shadows:** Shadows are highly diffused (Blur 40px+) with very low opacity (5-8%) using a tint of the Deep Charcoal color rather than pure black. This creates a "floating" effect for cards and modals.
*   **Fine Lines:** 0.5px or 1px hairlines in a slightly darker cream (#E5E2D9) are used to define boundaries without breaking the visual flow.
*   **Tonal Depth:** Depth is primarily created by placing #FDFBF7 (Secondary) elements on top of #F4F1EA (Neutral) backgrounds.

## Shapes

The shape language is **Soft and Reserved**. 

*   **Corners:** We use a "Soft" (4px) corner radius for most interactive elements. This provides a subtle nod to the organic nature of baking without the playfulness of fully rounded "pill" shapes. 
*   **Imagery:** Product photos should alternate between sharp corners for full-bleed editorial shots and soft corners for product cards.
*   **Icons:** Use "Light" weight icons with open strokes to match the fine-line philosophy of the system.

## Components

*   **Buttons:** Primary buttons use a solid fill of the accent color (#D4A373) with white or charcoal text. Secondary buttons are "ghost" style with a 1px charcoal border.
*   **Cards:** Product cards should have no visible borders; they rely on soft ambient shadows and generous internal padding (24px+) to define their shape.
*   **Input Fields:** Minimalist underlines or 1px charcoal borders on the bottom only. Labels remain small and float above the field.
*   **Chips/Tags:** Used for cake categories (e.g., "Seasonal", "Vegan"). Use a Neutral background with Label-sm typography.
*   **Interactive Dividers:** Horizontal lines that expand or darken slightly on scroll to guide the eye through the "Menu" experience.
*   **Additional Component - The "Flavor Profile" Scale:** A custom visual component using fine lines to indicate sweetness, richness, and texture for each cake.
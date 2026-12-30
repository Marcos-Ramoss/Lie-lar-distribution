import { definePreset } from '@primeuix/themes';
import Aura from '@primeuix/themes/aura';

export const LieLarTemaPreset = definePreset(Aura, {
  semantic: {
    primary: {
      50: '#f5f5f5',
      100: '#e5e5e5',
      200: '#cccccc',
      300: '#999999',
      400: '#666666',
      500: '#111111',
      600: '#111111',
      700: '#333333',
      800: '#222222',
      900: '#111111',
      950: '#000000'
    },
    colorScheme: {
      light: {
        primary: {
          color: '#111111',
          inverseColor: '#ffffff',
          hoverColor: '#333333',
          activeColor: '#000000'
        },
        surface: {
          0: '#ffffff',
          50: '#f5f5f5',
          100: '#e5e5e5',
          200: '#d4d4d4',
          300: '#a3a3a3',
          400: '#737373',
          500: '#525252',
          600: '#404040',
          700: '#333333',
          800: '#262626',
          900: '#111111',
          950: '#0a0a0a'
        }
      }
    }
  }
});

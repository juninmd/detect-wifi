const tsPlugin = require('@typescript-eslint/eslint-plugin');

// Flat config (ESLint 9+): same rule set as the old .eslintrc.js (plugin:@typescript-eslint/recommended).
module.exports = [{ ignores: ['dist/**', 'coverage/**'] }, ...tsPlugin.configs['flat/recommended']];

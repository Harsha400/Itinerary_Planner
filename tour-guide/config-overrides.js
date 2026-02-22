const ForkTsCheckerWebpackPlugin = require('fork-ts-checker-webpack-plugin');

module.exports = function override(webpackConfig, env) {
  // Find the ForkTsCheckerWebpackPlugin instance
  const plugin = webpackConfig.plugins.find(
    (p) => p.constructor.name === 'ForkTsCheckerWebpackPlugin'
  );

  if (plugin) {
    // Increase memory limit
    plugin.options.typescript.memoryLimit = 4096; // default is 2048
  }

  return webpackConfig;
};

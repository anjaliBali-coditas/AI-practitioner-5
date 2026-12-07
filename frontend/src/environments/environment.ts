// Production. The web server (nginx) forwards /api to the backend, so the address stays relative.
export const environment = {
  production: true,
  apiBaseUrl: '/api',
  /** Shows the demo sign-in hint on the login page. Must stay false in production. */
  showDemoLogins: false,
};

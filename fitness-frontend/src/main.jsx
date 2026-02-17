import { Provider } from "react-redux"
import { store } from "./store/store"
import App from "./App"
import ReactDOM from "react-dom/client"
import { AuthProvider } from "react-oauth2-code-pkce"
import { authConfig } from "./authConfig"
const root = ReactDOM.createRoot(document.getElementById('root'))
root.render(
  <AuthProvider authConfig={authConfig}>
    <Provider store={store}>
      <App />
    </Provider>
  </AuthProvider>
);

import { useAuth } from "../../auth/AuthProvider";

export default function LoginPage() {
  const { login } = useAuth();

  return (
    <main>
      <h1>Log in</h1>
      <p>Use your Keycloak account to continue.</p>
      <button type="button" onClick={() => void login()}>
        Continue with Keycloak
      </button>
    </main>
  );
}

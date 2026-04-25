import { useAuth } from "../../auth/AuthProvider";

export default function SignupPage() {
  const { signup } = useAuth();

  return (
    <main>
      <h1>Sign up</h1>
      <p>Create a Keycloak account to get started.</p>
      <button type="button" onClick={() => void signup()}>
        Continue with Keycloak
      </button>
    </main>
  );
}

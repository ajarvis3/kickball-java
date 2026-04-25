import { useAuth } from "../../auth/AuthProvider";
import "./ControlBar.css";

export default function ControlBar() {
  const { authenticated, initialized, login, signup, logout } = useAuth();

  return (
    <header className="control-bar" aria-label="Account controls">
      <div className="control-bar__brand">Kickball</div>
      <div className="control-bar__actions">
        {!initialized ? (
          <span className="control-bar__status">Checking session...</span>
        ) : authenticated ? (
          <button
            type="button"
            className="control-bar__button control-bar__button--secondary"
            onClick={() => void logout()}
          >
            Logout
          </button>
        ) : (
          <>
            <button
              type="button"
              className="control-bar__button control-bar__button--secondary"
              onClick={() => void login()}
            >
              Log in
            </button>
            <button
              type="button"
              className="control-bar__button control-bar__button--primary"
              onClick={() => void signup()}
            >
              Sign up
            </button>
          </>
        )}
      </div>
    </header>
  );
}

import { createContext, useContext, useEffect, useMemo, useState } from "react";
import type { ReactNode } from "react";
import { keycloak, keycloakConfigured } from "./keycloak";

type AuthContextValue = {
   authenticated: boolean;
   initialized: boolean;
   loading: boolean;
   login: () => Promise<void>;
   signup: () => Promise<void>;
   logout: () => Promise<void>;
};

const AuthContext = createContext<AuthContextValue | null>(null);

export function AuthProvider({ children }: { children: ReactNode }) {
   const [authenticated, setAuthenticated] = useState(false);
   const [initialized, setInitialized] = useState(false);
   const [loading, setLoading] = useState(true);

   useEffect(() => {
      if (!keycloak || !keycloakConfigured) {
         setLoading(false);
         setInitialized(true);
         return;
      }

      keycloak.onAuthSuccess = () => {
         setAuthenticated(true);
      };

      keycloak.onAuthLogout = () => {
         setAuthenticated(false);
      };

      keycloak.onTokenExpired = () => {
         keycloak
            .updateToken(30)
            .catch(() =>
               keycloak.logout({ redirectUri: globalThis.location.origin }),
            );
      };

      keycloak
         .init({
            onLoad: "check-sso",
            pkceMethod: "S256",
            checkLoginIframe: false,
         })
         .then((isAuthenticated) => {
            setAuthenticated(isAuthenticated);
            setInitialized(true);
         })
         .catch(() => {
            setAuthenticated(false);
            setInitialized(true);
         })
         .finally(() => {
            setLoading(false);
         });
   }, []);

   const value = useMemo<AuthContextValue>(
      () => ({
         authenticated,
         initialized,
         loading,
         login: async () => {
            if (!keycloak) {
               return;
            }

            await keycloak.login({ redirectUri: globalThis.location.origin });
         },
         signup: async () => {
            if (!keycloak) {
               return;
            }

            await keycloak.register({ redirectUri: globalThis.location.origin });
         },
         logout: async () => {
            if (!keycloak) {
               return;
            }

            await keycloak.logout({ redirectUri: globalThis.location.origin });
         },
      }),
      [authenticated, initialized, loading],
   );

   return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>;
}

export function useAuth() {
   const context = useContext(AuthContext);

   if (!context) {
      throw new Error("useAuth must be used within an AuthProvider");
   }

   return context;
}

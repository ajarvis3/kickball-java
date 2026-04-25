import Keycloak from "keycloak-js";

const realm = import.meta.env.VITE_KEYCLOAK_REALM;
const clientId = import.meta.env.VITE_KEYCLOAK_CLIENT_ID;
const url = import.meta.env.VITE_KEYCLOAK_URL;

export const keycloakConfigured =
  Boolean(url) && Boolean(realm) && Boolean(clientId);

export const keycloak = keycloakConfigured
  ? new Keycloak({
      clientId,
      realm,
      url,
    })
  : null;

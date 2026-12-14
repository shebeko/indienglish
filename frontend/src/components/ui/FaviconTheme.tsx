import { useEffect } from "react";
import { useTheme } from "next-themes";

const FaviconTheme = () => {
  const { resolvedTheme } = useTheme();

  useEffect(() => {
    const favicon = document.getElementById("favicon");

    if (favicon) {
      favicon.setAttribute(
        "href",
        resolvedTheme === "dark" ? "/favicon-dark.svg" : "/favicon-light.svg",
      );
    }
  }, [resolvedTheme]);

  return null;
};

export default FaviconTheme;

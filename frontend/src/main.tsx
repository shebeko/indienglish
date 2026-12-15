import { StrictMode } from "react";
import { createRoot } from "react-dom/client";
import "./index.css";
import { ReactQueryDevtools } from "@tanstack/react-query-devtools";
import { QueryClient, QueryClientProvider } from "@tanstack/react-query";
import { Provider } from "./components/ui/provider.tsx";
import { RouterProvider } from "react-router-dom";
import router from "./routes.tsx";
import { Toaster } from "./components/ui/toaster.tsx";
import { ApiError } from "./services/api-error";

const queryClient = new QueryClient({
  defaultOptions: {
    queries: {
      retry: (failureCount, error) => {
        if (error instanceof ApiError) {
          return error.status >= 500 && failureCount < 3;
        }

        return failureCount < 3;
      },
    },
  },
});

createRoot(document.getElementById("root")!).render(
  <StrictMode>
    <QueryClientProvider client={queryClient}>
      <Provider>
        <Toaster />
        <RouterProvider router={router} />
        <ReactQueryDevtools />
      </Provider>
    </QueryClientProvider>
  </StrictMode>,
);

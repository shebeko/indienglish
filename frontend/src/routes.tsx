import { createBrowserRouter } from "react-router-dom";
import HomePage from "./pages/HomePage";
import Layout from "./components/layout/Layout";
import ErrorPage from "./pages/ErrorPage";
import QuizSessionPage from "./pages/QuizSessionPage";
import QuizResultsPage from "./pages/QuizResultsPage";
import LoginPage from "./pages/LoginPage";
import QuizBrowserPage from "./pages/QuizBrowserPage";
import QuizDetailPage from "./pages/QuizDetailPage";
import ProtectedRoute from "./components/auth/ProtectedRoute";

const router = createBrowserRouter([
  {
    path: "/",
    element: <Layout />,
    errorElement: <ErrorPage />,
    children: [
      {
        index: true,
        element: <HomePage />,
      },
      {
        path: "sessions/:sessionUuid",
        element: <QuizSessionPage />,
      },
      {
        path: "sessions/:sessionUuid/results",
        element: <QuizResultsPage />,
      },
      {
        path: "login",
        element: <LoginPage />,
      },
      {
        element: <ProtectedRoute />,
        children: [
          {
            path: "quizzes",
            element: <QuizBrowserPage />,
          },
          {
            path: "quizzes/:id",
            element: <QuizDetailPage />,
          },
        ],
      },
    ],
  },
]);

export default router;

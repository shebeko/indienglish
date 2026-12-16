import { isRouteErrorResponse, useRouteError } from "react-router-dom";
import Header from "../components/layout/Header";
import FeedbackMessage from "../components/feedback/FeedbackMessage";

const ErrorPage = () => {
  const error = useRouteError();
  const errorMsg = isRouteErrorResponse(error)
    ? "This page does not exist"
    : "An unexpected error occurred";

  return (
    <>
      <Header />
      <FeedbackMessage title="Oops" message={errorMsg} />
    </>
  );
};

export default ErrorPage;

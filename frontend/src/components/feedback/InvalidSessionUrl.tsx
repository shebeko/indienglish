import FeedbackMessage from "./FeedbackMessage";

const InvalidSessionUrl = () => (
  <FeedbackMessage
    title="Invalid quiz session URL"
    message="The provided session ID is not a valid UUID"
    linkTo="/"
    linkLabel="⟵ Back to home"
  />
);

export default InvalidSessionUrl;

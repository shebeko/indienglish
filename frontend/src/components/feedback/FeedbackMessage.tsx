import { Flex, Heading, Text } from "@chakra-ui/react";
import { Link } from "react-router-dom";

interface Props {
  title: string;
  message: string;
  linkTo?: string;
  linkLabel?: string;
}

const FeedbackMessage = ({ title, message, linkTo, linkLabel }: Props) => {
  return (
    <Flex
      minHeight="60vh"
      direction="column"
      justify="center"
      align="center"
      gap={4}
      padding={5}
      textAlign="center"
    >
      <Heading size="lg">{title}</Heading>
      <Text color="fg.muted">{message}</Text>
      {linkTo && linkLabel && <Link to={linkTo}>{linkLabel}</Link>}
    </Flex>
  );
};

export default FeedbackMessage;

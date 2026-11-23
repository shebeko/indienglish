import { useState } from "react";
import type { ChangeEvent } from "react";
import {
  Box,
  Button,
  Container,
  Field,
  Heading,
  Input,
  Stack,
} from "@chakra-ui/react";
import useLogin from "../hooks/auth/useLogin";
import { useNavigate } from "react-router-dom";
import { toaster } from "../components/ui/toaster";

const LoginPage = () => {
  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");
  const navigate = useNavigate();

  const handleError = (error: unknown) => {
    console.error("Failed to log in", error);
    toaster.create({
      title: "Wrong username or password",
      description: "Please try again.",
      type: "error",
      duration: 5000,
    });
  };

  const loginMutation = useLogin(() => {
    navigate("/quizzes", { replace: true });
  }, handleError);

  const handleSubmit = (event: ChangeEvent<HTMLFormElement>) => {
    event.preventDefault();
    loginMutation.mutate({ username, password });
  };

  return (
    <Container
      maxW="md"
      paddingY={{ base: 8, md: 16 }}
      paddingX={{ base: 4, md: 6 }}
    >
      <Box
        borderWidth="1px"
        borderRadius={10}
        padding={{ base: 5, sm: 8 }}
        shadow="sm"
      >
        <Stack gap={6}>
          <Heading size="xl" textAlign="center">
            Sign in
          </Heading>

          <form onSubmit={handleSubmit}>
            <Stack gap={4}>
              <Field.Root required>
                <Field.Label>Username</Field.Label>
                <Input
                  value={username}
                  borderRadius={10}
                  onChange={(event) => setUsername(event.target.value)}
                  required
                />
              </Field.Root>

              <Field.Root required>
                <Field.Label>Password</Field.Label>
                <Input
                  type="password"
                  value={password}
                  borderRadius={10}
                  onChange={(event) => setPassword(event.target.value)}
                  required
                />
              </Field.Root>

              <Button
                type="submit"
                loading={loginMutation.isPending}
                disabled={loginMutation.isPending}
                width="full"
                colorPalette="blue"
                borderRadius={10}
              >
                Sign in
              </Button>
            </Stack>
          </form>
        </Stack>
      </Box>
    </Container>
  );
};

export default LoginPage;

import { useQuery } from "@tanstack/react-query";
import ms from "ms";
import APIClient from "../../services/api-client";
import type Topic from "../../entities/Topic";
import { CACHE_KEY_ALL_TOPICS } from "../../constants";

const apiClient = new APIClient<Topic>("/topics");

const useTopics = () =>
  useQuery({
    queryKey: CACHE_KEY_ALL_TOPICS,
    queryFn: apiClient.getAll,
    staleTime: ms("24h"),
  });

export default useTopics;

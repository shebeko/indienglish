import { useQuery } from "@tanstack/react-query";
import ms from "ms";
import APIClient from "../../services/api-client";
import type Source from "../../entities/Source";
import { CACHE_KEY_ALL_SOURCES } from "../../constants";

const apiClient = new APIClient<Source>("/sources");

const useSources = () =>
  useQuery({
    queryKey: CACHE_KEY_ALL_SOURCES,
    queryFn: apiClient.getAll,
    staleTime: ms("24h"),
  });

export default useSources;

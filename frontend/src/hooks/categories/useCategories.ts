import { useQuery } from "@tanstack/react-query";
import APIClient from "../../services/api-client";
import type Category from "../../entities/Category";
import { CACHE_KEY_ALL_CATEGORIES } from "../../constants";
import ms from "ms";

const apiClient = new APIClient<Category>("/categories");

const useCategories = () =>
  useQuery({
    queryKey: CACHE_KEY_ALL_CATEGORIES,
    queryFn: apiClient.getAll,
    staleTime: ms("24h"),
  });

export default useCategories;

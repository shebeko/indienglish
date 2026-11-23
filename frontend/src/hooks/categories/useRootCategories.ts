import { useQuery } from "@tanstack/react-query";
import APIClient from "../../services/api-client";
import type Category from "../../entities/Category";
import { CACHE_KEY_ROOT_CATEGORIES } from "../../constants";
// import major_categories from "../data/major_categories";
import ms from "ms";

const apiClient = new APIClient<Category>("/root_categories");

const useRootCategories = () =>
  useQuery({
    queryKey: CACHE_KEY_ROOT_CATEGORIES,
    queryFn: apiClient.getAll,
    staleTime: ms("24h"),
    // initialData: major_categories,
  });

export default useRootCategories;

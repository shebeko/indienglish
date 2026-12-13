import useRootCategories from "../../../hooks/categories/useRootCategories";
import useQuizQueryStore from "../../../store/quizQueryStore";
import { Button, Heading, List, Spinner } from "@chakra-ui/react";

const CategoryList = () => {
  const { data: categories, isPending, error } = useRootCategories();
  const selectedCategoryIds = useQuizQueryStore((s) => s.quizQuery.categoryIds);
  const toggleCategoryId = useQuizQueryStore((s) => s.toggleCategoryId);

  if (error) return null;
  if (isPending) return <Spinner />;

  return (
    <>
      <Heading
        fontSize="2xl"
        marginBottom={3}
        letterSpacing="0.08em"
        textTransform="uppercase"
      >
        Categories
      </Heading>
      <List.Root listStyleType="none">
        {categories?.map((category) => {
          const isSelected = selectedCategoryIds.includes(category.id);
          return (
            <List.Item key={category.id} paddingY="5px">
              <Button
                whiteSpace="normal"
                textAlign="left"
                backgroundColor={isSelected ? "blue.subtle" : "transparent"}
                onClick={() => toggleCategoryId(category.id)}
                fontSize={isSelected ? "lg" : "md"}
                variant="ghost"
              >
                {category.name}
              </Button>
            </List.Item>
          );
        })}
      </List.Root>
    </>
  );
};

export default CategoryList;

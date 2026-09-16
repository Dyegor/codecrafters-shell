public class Assignment {

    private final Map<String, BiFunction<Integer, Integer, Integer>> binaryOperators =
            Map.of(
                    "+", Integer::sum,
                    "-", (a, b) -> b - a,
                    "*", (a, b) -> a * b,
                    "/", (a, b) -> b / a
            );

    private final Map<String, Function<Integer, Integer>> unaryOperators =
            Map.of(
                    "abs", Math::abs,
                    "sqrt", a -> (int) Math.sqrt(a),
                    "neg", Math::negateExact
            );

    public int calculateResult(String[] tokens) {
        if (isNull(tokens) || tokens.length == 0) {
            throw new IllegalArgumentException("Invalid input");
        }

        Deque<Integer> operands = new ArrayDeque<>();

        for (String token : tokens) {
            if (token.matches("-?\\d+")) {
                operands.push(Integer.parseInt(token));
            } else {
                applyOperator(operands, token);
            }
        }

        if (operands.size() != 1) {
            throw new IllegalArgumentException("Invalid expression");
        }

        return operands.pop();
    }

    private void applyOperator(Deque<Integer> operands, String operator) {
        BiFunction<Integer, Integer, Integer> binaryOperation = binaryOperators.get(operator);

        if (nonNull(binaryOperation)) {
            if (operands.size() < 2) {
                throw new IllegalArgumentException("Not enough operands");
            }

            int first = operands.pop();
            int second = operands.pop();

            operands.push(binaryOperation.apply(first, second));
            return;
        }

        Function<Integer, Integer> unaryOperation = unaryOperators.get(operator);

        if (nonNull(unaryOperation)) {
            if (operands.isEmpty()) {
                throw new IllegalArgumentException("Not enough operands");
            }

            operands.push(unaryOperation.apply(operands.pop()));
            return;
        }

        throw new IllegalArgumentException("Invalid operator: " + operator);
    }

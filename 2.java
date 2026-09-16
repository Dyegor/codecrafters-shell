   private final Assignment assignment = new Assignment();

    @ParameterizedTest()
    @MethodSource("countCorrectTestCases")
    void countCorrect(String[] input, int expected) {
        assertEquals(expected, assignment.calculateResult(input));
    }

    static Stream<Arguments> countCorrectTestCases() {
        return Stream.of(
                Arguments.of(new String[]{"2", "1", "+", "3", "*"}, 9),
                Arguments.of(new String[]{"4", "13", "5", "/", "+"}, 6),
                Arguments.of(new String[]{"10", "6", "9", "3", "+", "-11", "*", "/", "*", "17", "+", "5", "+"}, 22)
        );
    }

    @Test
    void testThatThrowsExceptionOnInvalidInput() {
        Exception ex = assertThrows(IllegalArgumentException.class,
                () -> assignment.calculateResult(new String[]{"8", "9", "5"}));

        assertEquals("Invalid expression", ex.getMessage());
    }

    @Test
    void testThatThrowsExceptionWhenNotEnoughOperands() {
        Exception ex = assertThrows(IllegalArgumentException.class,
                () -> assignment.calculateResult(new String[]{"5", "1", "*", "+"}));

        assertEquals("Not enough operands", ex.getMessage());
    }

    @Test
    void testThatThrowsExceptionWhenUnknownOperator() {
        Exception ex = assertThrows(IllegalArgumentException.class,
                () -> assignment.calculateResult(new String[]{"1", "4", "&"}));

        assertEquals("Invalid operator: &", ex.getMessage());
    }

    @Test
    void testThatThrowsExceptionWhenInvalidInput() {
        Exception ex = assertThrows(IllegalArgumentException.class,
                () -> assignment.calculateResult(new String[]{}));

        assertEquals("Invalid input", ex.getMessage());
    }

    @Test
    void testThatThrowsExceptionWhenInputIsNull() {
        Exception ex = assertThrows(IllegalArgumentException.class,
                () -> assignment.calculateResult(null));

        assertEquals("Invalid input", ex.getMessage());
    }

    @ParameterizedTest
    @MethodSource("unaryOperatorTestCases")
    void unaryOperators(String[] input, int expected) {
        assertEquals(expected, assignment.calculateResult(input));
    }

    static Stream<Arguments> unaryOperatorTestCases() {
        return Stream.of(
                Arguments.of(new String[]{"-5", "abs"}, 5),
                Arguments.of(new String[]{"9", "sqrt"}, 3),
                Arguments.of(new String[]{"5", "neg"}, -5),
                Arguments.of(new String[]{"2", "3", "+", "neg"}, -5)
        );
    }

    @Test
    void testThatThrowsExceptionWhenUnaryOperatorHasNoOperand() {
        Exception ex = assertThrows(
                IllegalArgumentException.class,
                () -> assignment.calculateResult(new String[]{"abs"})
        );

        assertEquals("Not enough operands", ex.getMessage());
    }

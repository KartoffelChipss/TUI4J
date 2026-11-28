package org.strassburger.termkit4j;

import org.jspecify.annotations.NonNull;
import org.strassburger.colorlab4j.gradients.Gradient;
import org.strassburger.colorlab4j.gradients.spaces.RGBGradient;
import org.strassburger.termkit4j.console.*;
import org.strassburger.termkit4j.formatting.*;
import org.strassburger.termkit4j.formatting.ansi.AnsiColor;
import org.strassburger.termkit4j.formatting.layout.box.styles.BoxAlign;
import org.strassburger.termkit4j.formatting.layout.box.styles.BoxStyles;
import org.strassburger.termkit4j.formatting.layout.box.styles.BoxTitlePosition;
import org.strassburger.termkit4j.formatting.layout.flex.*;
import org.strassburger.termkit4j.formatting.layout.spinner.*;
import org.strassburger.termkit4j.formatting.layout.progressbar.*;
import org.strassburger.termkit4j.formatting.layout.box.*;
import org.strassburger.termkit4j.input.*;
import org.strassburger.termkit4j.input.validationrules.*;

public class TestMain {
    private static final String COMMA_DELIMITER = ",";
    private static final String LOREM_IPSUM = "Lorem ipsum dolor sit amet consectetur adipiscing elit. Quisque faucibus ex sapien vitae pellentesque sem placerat. In id cursus mi pretium tellus duis convallis. Tempus leo eu aenean sed diam urna tempor. Pulvinar vivamus fringilla lacus nec metus bibendum egestas. Iaculis massa nisl malesuada lacinia integer nunc posuere. Ut hendrerit semper vel class aptent taciti sociosqu. Ad litora torquent per conubia nostra inceptos himenaeos.";
    private static final Gradient<?> TESTGRADIENT = RGBGradient.fromHex("#6A11CB", "FEB47B");

//    public static void main(String[] args) {
//        Console console = new TerminalConsole();
//        Table table = new Table()
//                .style(TableStyles.UNICODE_BOX)
//                .wrap(true)
//                .hasHeader(true);
//
//        //List<List<String>> records = new ArrayList<>();
//        int i = 0;
//        try (BufferedReader br = new BufferedReader(new FileReader("anime.csv"))) {
//            String line;
//            while ((line = br.readLine()) != null) {
//                if (i > 30) break;
//                List<String> values = Arrays.asList(line.split(COMMA_DELIMITER));
//                //records.add(Arrays.asList(values));
////                console.println(String.join(", ", values));
//                table.stringRow(values);
//                i++;
//            }
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//
//        console.print(table);
//    }

//    public static void main(String[] args) {
//        var styledText =
//                StyledText.text("Hello,")
//                    .bg(RGBColor.fromHex("550000"))
//                    .fg(AnsiColor.MAGENTA)
//                    .bold()
//                .append("\n")
//                .append("This is a test of ")
//                .append(
//                        StyledText.text("styled text")
//                            .fg(AnsiColor.CYAN)
//                            .underline()
//                )
//                .append(".");
//
//        Printer printer = new ConsolePrinter();
//        printer.println(styledText);
//
//        FlexText flexText = new FlexText()
//                .part(StyledText.text("Part 1").fg(AnsiColor.YELLOW))
//                .part(StyledText.text("Part Zwei").fg(AnsiColor.GREEN))
//                .part(StyledText.text("Part 3").fg(AnsiColor.CYAN))
//                .part(StyledText.text("第四部分").fg(AnsiColor.MAGENTA))
//                .separatorChar(StyledText.text("⋅").fg(AnsiColor.BRIGHT_BLACK))
//                .justify(FlexJustify.SPACE_AROUND);
//        printer.println(flexText);
//
//        printer.println("heyyy");
//    }

    private static final class Rectangle {
        private int width;
        private int height;

        public Rectangle(int width, int height) {
            this.width = width;
            this.height = height;
        }

        public int getWidth() {
            return width;
        }

        public void setWidth(int width) {
            this.width = width;
        }

        public int getHeight() {
            return height;
        }

        public void setHeight(int height) {
            this.height = height;
        }

        @Override
        public String toString() {
            return "Rectangle{" +
                    "width=" + width +
                    ", height=" + height +
                    '}';
        }
    }

    public static void main(String[] args) throws InterruptedException {
        TerminalConsole console = new TerminalConsole();

        console.println(StyledText.text("Lorem ipsum dolor sit amet consectetur adipiscing elit. Quisque faucibus ex sapien vitae pellentesque sem placerat!").bgGradient(TESTGRADIENT));

        console.println(new Box(StyledText.text(LOREM_IPSUM).fg(AnsiColor.BRIGHT_WHITE))
                .grow(true)
                .align(BoxAlign.CENTER)
                .wrap(true)
                .padding(3, 1)
                .margin(2)
                .title(StyledText.text("This is a box").fgGradient(TESTGRADIENT))
                .titlePosition(BoxTitlePosition.TOP_RIGHT)
                .style(BoxStyles.ROUNDED));

        console.read(ContinueInput.withPrompt(StyledText.text("Continue?").fg(AnsiColor.RED)));

        console.println(
                new FlexText(
                        StyledText.text("Lorem ipsum dolor sit amet consectetur adipiscing elit. Quisque faucibus ex sapien vitae pellentesque sem placerat. In id cursus mi pretium tellus duis convallis. Tempus leo eu aenean sed diam urna tempor. Pulvinar vivamus fringilla lacus nec metus bibendum egestas. Iaculis massa nisl malesuada lacinia integer nunc posuere. Ut hendrerit semper vel class aptent taciti sociosqu. Ad litora torquent per conubia nostra inceptos himenaeos.").fgGradient(RGBGradient.fromHex("#6A11CB", "FEB47B")),
                        StyledText.text("Lorem ipsum dolor sit amet consectetur adipiscing elit. Quisque faucibus ex sapien vitae pellentesque sem placerat. In id cursus mi pretium tellus duis convallis. Tempus leo eu aenean sed diam urna tempor. Pulvinar vivamus fringilla lacus nec metus bibendum egestas. Iaculis massa nisl malesuada lacinia integer nunc posuere. Ut hendrerit semper vel class aptent taciti sociosqu. Ad litora torquent per conubia nostra inceptos himenaeos.")
                ).justify(FlexJustify.SPACE_BETWEEN).wrap(true)
        );

        console.println(
                new FlexText(
                        StyledText.text("This is a test text."),
                        StyledText.text("This is another text. This is another text. This is another text. This is another text. This is another text. This is another text. This is another text. This is another text. This is another text. This is another text. ")
                ).justify(FlexJustify.SPACE_BETWEEN).wrap(true)
        );

        Rectangle rectangle = new Rectangle(10, 20);

        console.println(rectangle);

        boolean start = console.read(BooleanInput.withPrompt("Continues? [Y/n] ")
                .defaultValue(true));
        if (!start) {
            console.println(StyledText.text("Alright. We're done then."));
            return;
        }

        String pwd = console.read(PasswordInput.withPrompt("Please enter your password: ").hidden());
        console.println("You entered: " + pwd);
        String pin = console.read(PasswordInput.withPrompt("PIN please: ").mask('*').inline(true));
        console.println("You entered: " + pin);

        console.println(StyledText.text("This is normal").fg(AnsiColor.GREEN));
        console.println(StyledText.text("This is italic").fg(AnsiColor.GREEN).italic());
        console.println(StyledText.text("This is dim").fg(AnsiColor.GREEN).dim());
        console.println(StyledText.text("This is blinking").fg(AnsiColor.GREEN).blinking());
        console.println(StyledText.text("This is hidden text").hidden()
                .append(StyledText.text("This is text right after").fg(AnsiColor.GREEN)));

        console.println(console.terminal().size().toString());

        console.println(FlexText.keyValue("Man", "1"));

        ProgressBar progressBar = new ProgressBar()
                .message(StyledText.text("Loading some stuff..."))
                .style(ProgressBarStyle.SQUARES);
        console.print(progressBar);

        for (int i = 0; i <= 100; i++) {
            Thread.sleep(50);
            progressBar.progress(i);
            progressBar.message(StyledText.text("Loading some stuff... " + i + "%"));
        }

        progressBar.complete(StyledText.text("✔ Loading complete!").fg(AnsiColor.GREEN).bold());

        Spinner spinner = new Spinner()
                .message(StyledText.text("Loading some stuff..."))
                .spinnerColor(AnsiColor.CYAN)
                .spinnerFrames(SpinnerFrames.SYNTHWAVE)
                .speedMs(100);
        console.print(spinner);

        for (int i = 0; i < 50; i++) {
            Thread.sleep(100);
            spinner.message(StyledText.text("Loading some stuff... " + (i + 1) * 2 + "%"));
        }

        spinner.stop(StyledText.text("✔ Loading complete!").fg(AnsiColor.GREEN).bold());

        console.println(" ");
        console.println(new FlexText(StyledText.text("Welcome to the TUI4J example application!").fg(AnsiColor.BLUE).bold()));
        console.println(" ");

        String name = console.read(TextInput
                .withPrompt("What is your name? ")
                .inline(true));

        String gender = console.read(SelectInput
                .<String>withPrompt("Select your gender: ")
                .option("Male", "Male")
                .option("Female", "Female")
                .option("Other", "Other")
                .optionsStyle(StyledText.text(" (%num%) ").fg(AnsiColor.CYAN).append("%label%")));

        console.clear();

        String email = console.read(TextInput
                .withPrompt("What is your email address?")
                .validationRule(
                        new ValidationRule<String>() {
                            @Override
                            public boolean validate(@NonNull String s) {
                                return s.contains("@") && s.contains(".");
                            }

                            @Override
                            public StyledText errorMessage() {
                                return StyledText.text("Email address must contain '@' and '.'").fg(AnsiColor.RED);
                            }
                        }
                ));

        String about = console.read(MultilineTextInput
                .withPrompt("Tell me about yourself: ")
                .validationRule(TextValidationRules.minLength(30)));

        int age = console.read(IntegerInput
                .withPrompt("How old are you? ")
                .validationRule(NumberValidationRules.greaterThan(0))
                .validationRule(NumberValidationRules.lessThan(150)));

        double height = console.read(DoubleInput
                .withPrompt("How tall are you? ")
                .validationRule(NumberValidationRules.greaterThan(0.0))
                .validationRule(NumberValidationRules.lessThan(3.0)));

        console.println(" ");
        console.println(StyledText.text("Your Inputs:").fg(AnsiColor.BRIGHT_WHITE).bold());
        console.println(new FlexText()
                .part(StyledText.text("Name ").fg(AnsiColor.BRIGHT_WHITE))
                .part(StyledText.text(" " + name).fg(AnsiColor.BRIGHT_WHITE))
                .justify(FlexJustify.SPACE_BETWEEN)
                .separatorChar(StyledText.text(".").fg(AnsiColor.BRIGHT_BLACK))
        );
        console.println(FlexText.keyValue("Email ", " " + email));
        console.println(FlexText.keyValue("Age ", " " + age));
        console.println(FlexText.keyValue("Height (m) ", " " + height));
        console.println(FlexText.keyValue("Gender ", " " + gender));
        console.println(" ");

        boolean shouldContinue = console.read(BooleanInput.withPrompt("Do you want to continue? (y/n) "));

        if (shouldContinue) {
            console.println("Continuing...");
        } else {
            console.println("Exiting...");
        }
    }
//
//    public static void main(String[] args) {
//        String[] testArgs = args;// "greet -n "franky".split(" ");
//        System.out.println("Executing with args: " + String.join(" ", testArgs));
//
//        Option<String> nameOption = Option.str("name", "n", "World");
//        Argument<String> nameArgument = Argument.str("name", true);
//
//        Command command = Command.root()
//                .subCommand(
//                        Command.named("greet")
//                                .option(nameOption)
//                                .handler(context -> {
//                                    String name = context.optionValue(nameOption);
//                                    System.out.println("Hello, " + name + "!");
//                                }),
//                        Command.named("farewell")
//                                .argument(nameArgument)
//                                .handler(context -> {
//                                    String name = context.argumentValue(nameArgument);
//                                    System.out.println("Goodbye, " + name + "!");
//                                })
//                );
//
//        try {
//            command.execute(testArgs);
//        } catch (CommandException e) {
//            System.err.println("Error: " + e.getMessage());
//        }
//    }

//    public static void main(String[] args) {
//
//        List<StyledText> headers = List.of(
//                StyledText.text("Name").fg(AnsiColor.BRIGHT_WHITE).bold(),
//                StyledText.text("Age").fg(AnsiColor.BRIGHT_WHITE).bold(),
//                StyledText.text("City").fg(AnsiColor.BRIGHT_WHITE).bold()
//        );
//
//        List<StyledText> row1 = List.of(
//                StyledText.text("Alice").fg(AnsiColor.CYAN),
//                StyledText.text("30").fg(AnsiColor.GREEN),
//                StyledText.text("New York").fg(AnsiColor.MAGENTA)
//        );
//
//        List<StyledText> row2 = List.of(
//                StyledText.text("Bob").fg(AnsiColor.CYAN),
//                StyledText.text("25").fg(AnsiColor.GREEN),
//                StyledText.text("Los Angeles").fg(AnsiColor.MAGENTA)
//        );
//
//        List<StyledText> row3 = List.of(
//                StyledText.text("Charlie").fg(AnsiColor.CYAN),
//                StyledText.text("35").fg(AnsiColor.GREEN),
//                StyledText.text("Chicago").fg(AnsiColor.MAGENTA)
//        );
//
//        Table table = new Table()
//                .style(TableStyles.UNICODE_BOX.withBorderColor(AnsiColor.BRIGHT_BLACK))
//                .hasHeader(true)
//                .columnGrow(0, 1)
//                .columnAlignment(0, ColumnAlign.START)
//                .columnAlignment(1, ColumnAlign.CENTER)
//                .columnAlignment(2, ColumnAlign.END)
//                .row(headers)
//                .row(row1)
//                .row(row2)
//                .row(row3);
//
//        TerminalConsole.system().println(table);
//    }
}

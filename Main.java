import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        try {
            CharStream input = CharStreams.fromFileName("entrada.txt");

            CalcLexer lexer = new CalcLexer(input);
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            CalcParser parser = new CalcParser(tokens);

            ParseTree tree = parser.prog();

            EvalVisitor visitor = new EvalVisitor();
            visitor.visit(tree);

        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}

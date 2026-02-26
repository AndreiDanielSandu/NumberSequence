package reuse.templatemethod;

public class TriangleNumbersSequence extends AbstractSequence {

  @Override
  protected int calculateTerm(int i) {
    return (i + 1) * (i + 2) / 2;
  }
}
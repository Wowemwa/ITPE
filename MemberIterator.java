import java.util.Iterator;
import java.util.List;

/**
 * Requirement 4: Apply Iterator design pattern.
 * Custom Iterator for the List of Members stored in the MemberSystemManager.
 */
public class MemberIterator implements Iterator<Member> {
    private final List<Member> members;
    private int index = 0;

    public MemberIterator(List<Member> members) {
        this.members = members;
    }

    @Override
    public boolean hasNext() {
        return index < members.size();
    }

    @Override
    public Member next() {
        if (!hasNext()) {
            // Throwing an exception is the standard contract for Iterator
            throw new java.util.NoSuchElementException();
        }
        return members.get(index++);
    }
}
import java.util.List;
import static java.util.List.of;

public class AssetLifecycleTest {
    static void check(boolean ok) { if (!ok) throw new AssertionError(); }
    static AssetLifecycle.Event event(String id, String action) {
        return new AssetLifecycle.Event(id, AssetLifecycle.Action.valueOf(action));
    }
    public static void main(String[] args) {
        String id = "AST-0001";
        var events = AssetLifecycle.replay(of(event(id,"ASSIGN"), event(id,"REGISTER"), event(id,"ASSIGN"),
            event(id,"RETIRE"), event(id,"RETURN"), event(id,"SEND_REPAIR"), event(id,"FIX"), event(id,"RETIRE"), event(id,"ASSIGN")));
        check(events.get(0).state() == null && events.get(0).status().equals("REJECTED"));
        check(events.get(3).state() == AssetLifecycle.State.ASSIGNED && events.get(3).status().equals("REJECTED"));
        check(events.get(5).state() == AssetLifecycle.State.REPAIR);
        check(events.get(7).state() == AssetLifecycle.State.RETIRED);
        check(events.get(8).state() == AssetLifecycle.State.RETIRED && events.get(8).status().equals("REJECTED"));
        check(AssetLifecycle.replay(List.of()).isEmpty());
        var separate = AssetLifecycle.replay(of(event(id,"REGISTER"), event("AST-0002","REGISTER"), event(id,"REGISTER")));
        check(separate.get(1).state() == AssetLifecycle.State.IN_STOCK && separate.get(2).status().equals("REJECTED"));
        try { AssetLifecycle.replay(of(event("BAD", "REGISTER"))); throw new AssertionError("Expected invalid ID rejection"); }
        catch (IllegalArgumentException expected) { }
        System.out.println("PASS: unregistered, invalid transition, repair, retirement, empty, isolation, duplicate registration, invalid ID");
    }
}

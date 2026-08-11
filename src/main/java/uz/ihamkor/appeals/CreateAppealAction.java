package uz.ihamkor.appeals;
// TR-5: create-appeal endpoint — validates ЭЦП, persists, sets status = new.
public class CreateAppealAction {
    public String execute(String tin, boolean hasEcp) {
        if (!hasEcp) throw new IllegalStateException("ЭЦП required to submit an appeal");
        // persist appeal, initial status
        return "new";
    }
}

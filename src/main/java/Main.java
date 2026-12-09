import DBConnections.DBConnection;

interface IEmpty {}

static class Messages implements IEmpty {
    public boolean _isBlank(String messageHeader) {
        return messageHeader.contentEquals("");
    }
}

public String upper(String message) {
    return message.toUpperCase();
}

public void SendMessage() {
    System.out.println(this.upper("Empty"));
}

enum Routes {
    Home,
    Math
}

String GetRoute(Routes route) {

    if (route.equals(Routes.Home)) {
        return "/";
    }

    return route.equals(Routes.Math) ? "/Math" : null;
}

void main() {

    VersionConf conf = new VersionConf();
    conf.get();

    Messages messageHeader = new Messages();
    Scanner scan = new Scanner(System.in);
    String s = scan.nextLine();
    int i = s.length();

    if (i > 1) {

        if (messageHeader._isBlank(s)) {
            SendMessage();
        }

        if (s.contains("/")) {
            Routes home = Routes.Home;
            System.out.println(GetRoute(home));
        } else if (s.contains("/Math")) {
            Routes math = Routes.Math;
            System.out.println(GetRoute(math));
        }

        DBConnection db = new DBConnection();
        db.onConnectionStatus(s);

        System.out.println("Command from User: " + s);
    }

    scan.close();
}

static class VersionConf {

    private final String VERSION_CURRENT;

    public VersionConf() {
        this.VERSION_CURRENT = "1.0.0";
    }

    public void get() {
        System.out.println("Your Current Version: " + this.VERSION_CURRENT);
    }
}
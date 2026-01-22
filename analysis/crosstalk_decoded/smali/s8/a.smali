.class public Ls8/a;
.super Lt8/b;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lt8/b;-><init>()V

    return-void
.end method

.method public static b()V
    .locals 2

    sget-object v0, Lt8/a;->n:Lt8/b;

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const-class v0, Lme/carda/awesome_notifications/DartNotificationActionReceiver;

    sput-object v0, Lt8/a;->i:Ljava/lang/Class;

    const-class v0, Lme/carda/awesome_notifications/DartDismissedNotificationReceiver;

    sput-object v0, Lt8/a;->j:Ljava/lang/Class;

    const-class v0, Lme/carda/awesome_notifications/DartScheduledNotificationReceiver;

    sput-object v0, Lt8/a;->k:Ljava/lang/Class;

    const-class v0, Lme/carda/awesome_notifications/DartBackgroundService;

    sput-object v0, Lt8/a;->l:Ljava/lang/Class;

    new-instance v0, Ls8/a;

    invoke-direct {v0}, Ls8/a;-><init>()V

    sput-object v0, Lt8/a;->n:Lt8/b;

    sget-object v0, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_1

    const-string v0, "AwesomeNotificationsFlutterExtension"

    const-string v1, "Flutter extensions attached to Awesome Notification\'s core."

    invoke-static {v0, v1}, Le9/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    return-void
.end method


# virtual methods
.method public a(Landroid/content/Context;)V
    .locals 0

    invoke-static {}, Ls8/d;->o()V

    const-class p1, Ls8/c;

    invoke-static {p1}, Lu8/a;->d(Ljava/lang/Class;)V

    return-void
.end method

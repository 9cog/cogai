.class public Lf9/d;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:Lf9/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lf9/p<",
            "Lg9/e;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, Lf9/p;

    invoke-static {}, Lk9/o;->c()Lk9/o;

    move-result-object v1

    const-class v2, Lg9/e;

    const-string v3, "ChannelGroupManager"

    const-string v4, "NotificationChannelGroup"

    invoke-direct {v0, v1, v3, v2, v4}, Lf9/p;-><init>(Lk9/o;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)V

    sput-object v0, Lf9/d;->a:Lf9/p;

    return-void
.end method

.method public static a(Landroid/content/Context;Ljava/lang/String;)Lg9/e;
    .locals 2

    sget-object v0, Lf9/d;->a:Lf9/p;

    const-string v1, "channelGroup"

    invoke-virtual {v0, p0, v1, p1}, Lf9/p;->c(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lg9/a;

    move-result-object p0

    check-cast p0, Lg9/e;

    return-object p0
.end method

.method public static b(Landroid/content/Context;Lg9/e;)V
    .locals 3

    :try_start_0
    invoke-virtual {p1, p0}, Lg9/e;->Q(Landroid/content/Context;)V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1a

    if-lt v0, v1, :cond_0

    invoke-static {p0, p1}, Lf9/d;->c(Landroid/content/Context;Lg9/e;)V

    :cond_0
    sget-object v0, Lf9/d;->a:Lf9/p;

    const-string v1, "channelGroup"

    iget-object v2, p1, Lg9/e;->j:Ljava/lang/String;

    invoke-virtual {v0, p0, v1, v2, p1}, Lf9/p;->h(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lg9/a;)Ljava/lang/Boolean;
    :try_end_0
    .catch Lb9/a; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p0

    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    :goto_0
    return-void
.end method

.method public static c(Landroid/content/Context;Lg9/e;)V
    .locals 2

    const-string v0, "notification"

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/app/NotificationManager;

    new-instance v0, Landroid/app/NotificationChannelGroup;

    iget-object v1, p1, Lg9/e;->j:Ljava/lang/String;

    iget-object p1, p1, Lg9/e;->i:Ljava/lang/String;

    invoke-direct {v0, v1, p1}, Landroid/app/NotificationChannelGroup;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;)V

    invoke-static {p0, v0}, Landroidx/core/app/j1;->a(Landroid/app/NotificationManager;Landroid/app/NotificationChannelGroup;)V

    return-void
.end method

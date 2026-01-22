.class public Lf9/e;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final c:Lf9/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lf9/p<",
            "Lg9/f;",
            ">;"
        }
    .end annotation
.end field

.field private static d:Lf9/e;


# instance fields
.field private final a:Lk9/o;

.field private final b:Lk9/a;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, Lf9/p;

    invoke-static {}, Lk9/o;->c()Lk9/o;

    move-result-object v1

    const-class v2, Lg9/f;

    const-string v3, "ChannelManager"

    const-string v4, "NotificationChannelModel"

    invoke-direct {v0, v1, v3, v2, v4}, Lf9/p;-><init>(Lk9/o;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)V

    sput-object v0, Lf9/e;->c:Lf9/p;

    return-void
.end method

.method private constructor <init>(Lk9/o;Lk9/a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lf9/e;->a:Lk9/o;

    iput-object p2, p0, Lf9/e;->b:Lk9/a;

    return-void
.end method

.method private a(Lg9/f;Landroid/app/NotificationChannel;)Z
    .locals 4

    invoke-virtual {p2}, Landroid/app/NotificationChannel;->getSound()Landroid/net/Uri;

    move-result-object v0

    iget-object v1, p1, Lg9/f;->s:[J

    invoke-virtual {p2}, Landroid/app/NotificationChannel;->getVibrationPattern()[J

    move-result-object v2

    invoke-static {v1, v2}, Ljava/util/Arrays;->equals([J[J)Z

    move-result v1

    if-eqz v1, :cond_3

    iget-object v1, p1, Lg9/f;->x:Ljava/lang/String;

    invoke-virtual {p2}, Landroid/app/NotificationChannel;->getGroup()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    iget-object v1, p1, Lg9/f;->l:Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    invoke-virtual {p2}, Landroid/app/NotificationChannel;->canShowBadge()Z

    move-result v2

    if-ne v1, v2, :cond_3

    iget-object v1, p1, Lg9/f;->u:Ljava/lang/Integer;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-virtual {p2}, Landroid/app/NotificationChannel;->getLightColor()I

    move-result v2

    if-ne v1, v2, :cond_3

    :cond_0
    iget-object v1, p1, Lg9/f;->G:Lme/carda/awesome_notifications/core/enumerators/n;

    invoke-static {}, Lme/carda/awesome_notifications/core/enumerators/n;->values()[Lme/carda/awesome_notifications/core/enumerators/n;

    move-result-object v2

    invoke-virtual {p2}, Landroid/app/NotificationChannel;->getLockscreenVisibility()I

    move-result v3

    aget-object v2, v2, v3

    if-ne v1, v2, :cond_3

    iget-object v1, p1, Lg9/f;->n:Lme/carda/awesome_notifications/core/enumerators/i;

    invoke-static {}, Lme/carda/awesome_notifications/core/enumerators/i;->values()[Lme/carda/awesome_notifications/core/enumerators/i;

    move-result-object v2

    invoke-virtual {p2}, Landroid/app/NotificationChannel;->getImportance()I

    move-result p2

    aget-object p2, v2, p2

    if-ne v1, p2, :cond_3

    iget-object p2, p1, Lg9/f;->o:Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-nez p2, :cond_1

    if-eqz v0, :cond_2

    :cond_1
    invoke-virtual {v0}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    move-result-object p2

    iget-object p1, p1, Lg9/f;->p:Ljava/lang/String;

    invoke-virtual {p2, p1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_2

    goto :goto_0

    :cond_2
    const/4 p1, 0x0

    goto :goto_1

    :cond_3
    :goto_0
    const/4 p1, 0x1

    :goto_1
    return p1
.end method

.method private b(Lg9/f;Landroid/app/NotificationChannel;)Z
    .locals 2

    invoke-virtual {p2}, Landroid/app/NotificationChannel;->getName()Ljava/lang/CharSequence;

    move-result-object v0

    iget-object v1, p1, Lg9/f;->j:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p2}, Landroid/app/NotificationChannel;->getDescription()Ljava/lang/String;

    move-result-object p2

    iget-object p1, p1, Lg9/f;->k:Ljava/lang/String;

    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    :goto_1
    return p1
.end method

.method public static h()Lf9/e;
    .locals 3

    sget-object v0, Lf9/e;->d:Lf9/e;

    if-nez v0, :cond_0

    new-instance v0, Lf9/e;

    invoke-static {}, Lk9/o;->c()Lk9/o;

    move-result-object v1

    invoke-static {}, Lk9/a;->f()Lk9/a;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Lf9/e;-><init>(Lk9/o;Lk9/a;)V

    sput-object v0, Lf9/e;->d:Lf9/e;

    :cond_0
    sget-object v0, Lf9/e;->d:Lf9/e;

    return-object v0
.end method

.method private j(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p0, p1}, Lf9/e;->f(Landroid/content/Context;)Landroid/app/NotificationManager;

    move-result-object p1

    invoke-static {p1, p2}, Landroidx/core/app/d1;->a(Landroid/app/NotificationManager;Ljava/lang/String;)V

    iget-object p2, p0, Lf9/e;->a:Lk9/o;

    invoke-virtual {p2, p3}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-nez p2, :cond_0

    invoke-static {p1, p3}, Landroidx/core/app/d1;->a(Landroid/app/NotificationManager;Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method private n(Landroid/content/Context;Lg9/f;Lg9/f;Ljava/lang/Boolean;)V
    .locals 9

    const/4 v0, 0x0

    invoke-virtual {p3, p1, v0}, Lg9/f;->U(Landroid/content/Context;Z)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p3, Lg9/f;->i:Ljava/lang/String;

    invoke-virtual {p0, p1, v2, v1}, Lf9/e;->e(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/app/NotificationChannel;

    move-result-object v2

    const/4 v3, 0x1

    const-string v4, "Notification channel "

    const-string v5, "ChannelManager"

    if-nez v2, :cond_1

    if-eqz p2, :cond_0

    iget-object p4, p2, Lg9/f;->i:Ljava/lang/String;

    iget-object p2, p2, Lg9/f;->j:Ljava/lang/String;

    invoke-virtual {p0, p1, p4, p2}, Lf9/e;->l(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    invoke-virtual {p0, p1, p3, v3}, Lf9/e;->p(Landroid/content/Context;Lg9/f;Z)V

    sget-object p1, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_5

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p2, p3, Lg9/f;->j:Ljava/lang/String;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, " created"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_0
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v5, p1}, Le9/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_3

    :cond_1
    invoke-virtual {v2}, Landroid/app/NotificationChannel;->getId()Ljava/lang/String;

    move-result-object p2

    iget-object v6, p3, Lg9/f;->i:Ljava/lang/String;

    invoke-virtual {v6, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    const-string v7, " updated with forceUpdate"

    const-string v8, " updated"

    if-eqz v6, :cond_3

    invoke-virtual {p4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p4

    if-eqz p4, :cond_2

    invoke-direct {p0, p3, v2}, Lf9/e;->a(Lg9/f;Landroid/app/NotificationChannel;)Z

    move-result p4

    if-eqz p4, :cond_2

    const/4 p4, 0x0

    invoke-direct {p0, p1, p2, p4}, Lf9/e;->j(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p3, v0}, Lf9/e;->p(Landroid/content/Context;Lg9/f;Z)V

    sget-object p1, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_5

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    goto :goto_1

    :cond_2
    invoke-direct {p0, p3, v2}, Lf9/e;->b(Lg9/f;Landroid/app/NotificationChannel;)Z

    move-result p2

    if-eqz p2, :cond_5

    invoke-virtual {p0, p1, p3, v3}, Lf9/e;->p(Landroid/content/Context;Lg9/f;Z)V

    sget-object p1, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_5

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    goto :goto_2

    :cond_3
    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_4

    invoke-virtual {p4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p4

    if-eqz p4, :cond_4

    invoke-direct {p0, p1, p2, v1}, Lf9/e;->j(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p3, v0}, Lf9/e;->p(Landroid/content/Context;Lg9/f;Z)V

    sget-object p1, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_5

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    :goto_1
    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p2, p3, Lg9/f;->j:Ljava/lang/String;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_0

    :cond_4
    invoke-direct {p0, p3, v2}, Lf9/e;->b(Lg9/f;Landroid/app/NotificationChannel;)Z

    move-result p2

    if-eqz p2, :cond_5

    invoke-virtual {p0, p1, p3, v0}, Lf9/e;->p(Landroid/content/Context;Lg9/f;Z)V

    sget-object p1, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_5

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    :goto_2
    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p2, p3, Lg9/f;->j:Ljava/lang/String;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto/16 :goto_0

    :cond_5
    :goto_3
    return-void
.end method

.method private q(Lg9/f;Landroid/app/NotificationChannel;)V
    .locals 1

    invoke-virtual {p2}, Landroid/app/NotificationChannel;->getName()Ljava/lang/CharSequence;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p1, Lg9/f;->j:Ljava/lang/String;

    invoke-virtual {p2}, Landroid/app/NotificationChannel;->getDescription()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p1, Lg9/f;->k:Ljava/lang/String;

    invoke-virtual {p2}, Landroid/app/NotificationChannel;->canShowBadge()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    iput-object v0, p1, Lg9/f;->l:Ljava/lang/Boolean;

    invoke-virtual {p2}, Landroid/app/NotificationChannel;->getSound()Landroid/net/Uri;

    move-result-object v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    iput-object v0, p1, Lg9/f;->o:Ljava/lang/Boolean;

    invoke-virtual {p2}, Landroid/app/NotificationChannel;->shouldShowLights()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    iput-object v0, p1, Lg9/f;->t:Ljava/lang/Boolean;

    invoke-virtual {p2}, Landroid/app/NotificationChannel;->shouldVibrate()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    iput-object v0, p1, Lg9/f;->r:Ljava/lang/Boolean;

    invoke-virtual {p2}, Landroid/app/NotificationChannel;->getImportance()I

    move-result p2

    invoke-static {p2}, Lme/carda/awesome_notifications/core/enumerators/i;->i(I)Lme/carda/awesome_notifications/core/enumerators/i;

    move-result-object p2

    iput-object p2, p1, Lg9/f;->n:Lme/carda/awesome_notifications/core/enumerators/i;

    return-void
.end method


# virtual methods
.method public c(Landroid/content/Context;)V
    .locals 1

    sget-object v0, Lf9/e;->c:Lf9/p;

    invoke-virtual {v0, p1}, Lf9/p;->a(Landroid/content/Context;)Z

    return-void
.end method

.method public d(Landroid/content/Context;Ljava/lang/String;)Landroid/app/NotificationChannel;
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, p1, p2, v0}, Lf9/e;->e(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/app/NotificationChannel;

    move-result-object p1

    return-object p1
.end method

.method public e(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/app/NotificationChannel;
    .locals 5

    invoke-virtual {p0, p1}, Lf9/e;->f(Landroid/content/Context;)Landroid/app/NotificationManager;

    move-result-object p1

    if-eqz p2, :cond_0

    invoke-static {p1, p2}, Landroidx/core/app/h1;->a(Landroid/app/NotificationManager;Ljava/lang/String;)Landroid/app/NotificationChannel;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    invoke-static {p1}, Landroidx/core/app/e1;->a(Landroid/app/NotificationManager;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/app/NotificationChannel;

    invoke-virtual {v1}, Landroid/app/NotificationChannel;->getId()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, "_"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_1

    return-object v1

    :cond_2
    if-nez p3, :cond_3

    const/4 p1, 0x0

    return-object p1

    :cond_3
    invoke-static {p1, p3}, Landroidx/core/app/h1;->a(Landroid/app/NotificationManager;Ljava/lang/String;)Landroid/app/NotificationChannel;

    move-result-object p1

    return-object p1
.end method

.method public f(Landroid/content/Context;)Landroid/app/NotificationManager;
    .locals 1

    const-string v0, "notification"

    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/app/NotificationManager;

    return-object p1
.end method

.method public g(Landroid/content/Context;Ljava/lang/String;)Lg9/f;
    .locals 6

    iget-object v0, p0, Lf9/e;->a:Lk9/o;

    invoke-virtual {v0, p2}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v1, 0x0

    const-string v2, "ChannelManager"

    if-eqz v0, :cond_1

    sget-object p1, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_0

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "\'"

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, "\' cannot be empty or null"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v2, p1}, Le9/a;->e(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    return-object v1

    :cond_1
    sget-object v0, Lf9/e;->c:Lf9/p;

    const-string v3, "channels"

    invoke-virtual {v0, p1, v3, p2}, Lf9/p;->c(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lg9/a;

    move-result-object v0

    check-cast v0, Lg9/f;

    const-string v3, "\' was not found"

    if-nez v0, :cond_3

    sget-object p1, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_2

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "Channel model \'"

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v2, p1}, Le9/a;->e(Ljava/lang/String;Ljava/lang/String;)V

    :cond_2
    return-object v1

    :cond_3
    invoke-virtual {v0, p1}, Lg9/f;->W(Landroid/content/Context;)V

    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v5, 0x1a

    if-lt v4, v5, :cond_7

    invoke-virtual {p0, p1, p2}, Lf9/e;->d(Landroid/content/Context;Ljava/lang/String;)Landroid/app/NotificationChannel;

    move-result-object p1

    const-string v4, "Android native channel \'"

    if-nez p1, :cond_5

    sget-object p1, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_4

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v2, p1}, Le9/a;->e(Ljava/lang/String;Ljava/lang/String;)V

    :cond_4
    return-object v1

    :cond_5
    invoke-virtual {p1}, Landroid/app/NotificationChannel;->getImportance()I

    move-result v1

    if-nez v1, :cond_6

    sget-object v1, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_6

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, "\' is disabled"

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {v2, p2}, Le9/a;->e(Ljava/lang/String;Ljava/lang/String;)V

    :cond_6
    invoke-direct {p0, v0, p1}, Lf9/e;->q(Lg9/f;Landroid/app/NotificationChannel;)V

    :cond_7
    return-object v0
.end method

.method public i(Landroid/content/Context;Ljava/lang/String;)Z
    .locals 4

    iget-object v0, p0, Lf9/e;->a:Lk9/o;

    invoke-virtual {v0, p2}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    return v1

    :cond_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1a

    const/4 v3, 0x1

    if-lt v0, v2, :cond_4

    invoke-virtual {p0, p1, p2}, Lf9/e;->d(Landroid/content/Context;Ljava/lang/String;)Landroid/app/NotificationChannel;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroid/app/NotificationChannel;->getImportance()I

    move-result p1

    if-eqz p1, :cond_1

    const/4 v1, 0x1

    :cond_1
    return v1

    :cond_2
    invoke-virtual {p0, p1, p2}, Lf9/e;->g(Landroid/content/Context;Ljava/lang/String;)Lg9/f;

    move-result-object p2

    invoke-virtual {p2, p1, v1}, Lg9/f;->U(Landroid/content/Context;Z)Ljava/lang/String;

    move-result-object p2

    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0, p2}, Lf9/e;->e(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/app/NotificationChannel;

    move-result-object p1

    if-eqz p1, :cond_3

    invoke-virtual {p1}, Landroid/app/NotificationChannel;->getImportance()I

    move-result p1

    if-eqz p1, :cond_3

    const/4 v1, 0x1

    :cond_3
    return v1

    :cond_4
    invoke-virtual {p0, p1, p2}, Lf9/e;->g(Landroid/content/Context;Ljava/lang/String;)Lg9/f;

    move-result-object p1

    if-eqz p1, :cond_5

    invoke-virtual {p1}, Lg9/f;->V()Z

    move-result p1

    if-eqz p1, :cond_5

    const/4 v1, 0x1

    :cond_5
    return v1
.end method

.method public k(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/Boolean;
    .locals 3

    invoke-virtual {p0, p1, p2}, Lf9/e;->g(Landroid/content/Context;Ljava/lang/String;)Lg9/f;

    move-result-object v0

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1a

    if-lt v1, v2, :cond_1

    if-eqz v0, :cond_0

    const/4 v1, 0x0

    invoke-virtual {v0, p1, v1}, Lg9/f;->U(Landroid/content/Context;Z)Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-direct {p0, p1, p2, v0}, Lf9/e;->j(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    sget-object v0, Lf9/e;->c:Lf9/p;

    const-string v1, "channels"

    invoke-virtual {v0, p1, v1, p2}, Lf9/p;->f(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method

.method public l(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V
    .locals 5

    invoke-virtual {p0, p1}, Lf9/e;->f(Landroid/content/Context;)Landroid/app/NotificationManager;

    move-result-object p1

    invoke-static {p1}, Landroidx/core/app/e1;->a(Landroid/app/NotificationManager;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/app/NotificationChannel;

    invoke-virtual {v1}, Landroid/app/NotificationChannel;->getId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_0

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v3

    const/16 v4, 0x20

    if-ne v3, v4, :cond_0

    invoke-virtual {v1}, Landroid/app/NotificationChannel;->getName()Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1, p3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-static {p1, v2}, Landroidx/core/app/d1;->a(Landroid/app/NotificationManager;Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    return-void
.end method

.method public m(Landroid/content/Context;Lme/carda/awesome_notifications/core/enumerators/b;Ljava/lang/String;)Landroid/net/Uri;
    .locals 1

    iget-object v0, p0, Lf9/e;->a:Lk9/o;

    invoke-virtual {v0, p3}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_2

    sget-object p1, Lf9/e$a;->a:[I

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result p2

    aget p1, p1, p2

    const/4 p2, 0x2

    const/4 p3, 0x1

    if-eq p1, p3, :cond_1

    if-eq p1, p2, :cond_0

    goto :goto_0

    :cond_0
    const/4 p2, 0x4

    goto :goto_0

    :cond_1
    const/4 p2, 0x1

    :goto_0
    invoke-static {p2}, Landroid/media/RingtoneManager;->getDefaultUri(I)Landroid/net/Uri;

    move-result-object p1

    goto :goto_1

    :cond_2
    iget-object p2, p0, Lf9/e;->b:Lk9/a;

    invoke-virtual {p2, p1, p3}, Lk9/a;->e(Landroid/content/Context;Ljava/lang/String;)I

    move-result p2

    if-lez p2, :cond_3

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "android.resource://"

    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p1}, Lt8/a;->K(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "/"

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    goto :goto_1

    :cond_3
    const/4 p1, 0x0

    :goto_1
    return-object p1
.end method

.method public o(Landroid/content/Context;Lg9/f;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lf9/e;
    .locals 3

    invoke-virtual {p2, p1}, Lg9/f;->W(Landroid/content/Context;)V

    invoke-virtual {p2, p1}, Lg9/f;->Q(Landroid/content/Context;)V

    iget-object v0, p2, Lg9/f;->i:Ljava/lang/String;

    invoke-virtual {p0, p1, v0}, Lf9/e;->g(Landroid/content/Context;Ljava/lang/String;)Lg9/f;

    move-result-object v0

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p3

    if-eqz p3, :cond_0

    if-eqz v0, :cond_0

    invoke-virtual {v0, p2}, Lg9/f;->equals(Ljava/lang/Object;)Z

    move-result p3

    if-nez p3, :cond_0

    return-object p0

    :cond_0
    sget p3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1a

    const-string v2, "channels"

    if-ge p3, v1, :cond_3

    if-eqz v0, :cond_1

    invoke-virtual {v0, p2}, Lg9/f;->equals(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_1

    return-object p0

    :cond_1
    sget-object p3, Lf9/e;->c:Lf9/p;

    iget-object p4, p2, Lg9/f;->i:Ljava/lang/String;

    invoke-virtual {p3, p1, v2, p4, p2}, Lf9/p;->h(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lg9/a;)Ljava/lang/Boolean;

    invoke-virtual {p3, p1}, Lf9/p;->a(Landroid/content/Context;)Z

    sget-object p1, Lt8/a;->h:Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_4

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string p3, "Notification channel "

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p2, p2, Lg9/f;->j:Ljava/lang/String;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-nez v0, :cond_2

    const-string p2, " created"

    goto :goto_0

    :cond_2
    const-string p2, " updated"

    :goto_0
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string p2, "ChannelManager"

    invoke-static {p2, p1}, Le9/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    :cond_3
    sget-object p3, Lf9/e;->c:Lf9/p;

    iget-object v1, p2, Lg9/f;->i:Ljava/lang/String;

    invoke-virtual {p3, p1, v2, v1, p2}, Lf9/p;->h(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lg9/a;)Ljava/lang/Boolean;

    invoke-virtual {p3, p1}, Lf9/p;->a(Landroid/content/Context;)Z

    invoke-direct {p0, p1, v0, p2, p4}, Lf9/e;->n(Landroid/content/Context;Lg9/f;Lg9/f;Ljava/lang/Boolean;)V

    :cond_4
    :goto_1
    return-object p0
.end method

.method public p(Landroid/content/Context;Lg9/f;Z)V
    .locals 8

    invoke-virtual {p0, p1}, Lf9/e;->f(Landroid/content/Context;)Landroid/app/NotificationManager;

    move-result-object v0

    new-instance v1, Landroid/app/NotificationChannel;

    if-eqz p3, :cond_0

    iget-object p3, p2, Lg9/f;->i:Ljava/lang/String;

    goto :goto_0

    :cond_0
    const/4 p3, 0x0

    invoke-virtual {p2, p1, p3}, Lg9/f;->U(Landroid/content/Context;Z)Ljava/lang/String;

    move-result-object p3

    :goto_0
    iget-object v2, p2, Lg9/f;->j:Ljava/lang/String;

    iget-object v3, p2, Lg9/f;->n:Lme/carda/awesome_notifications/core/enumerators/i;

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    invoke-direct {v1, p3, v2, v3}, Landroid/app/NotificationChannel;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;I)V

    iget-object p3, p2, Lg9/f;->k:Ljava/lang/String;

    invoke-virtual {v1, p3}, Landroid/app/NotificationChannel;->setDescription(Ljava/lang/String;)V

    iget-object p3, p0, Lf9/e;->a:Lk9/o;

    iget-object v2, p2, Lg9/f;->m:Ljava/lang/String;

    invoke-virtual {p3, v2}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object p3

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p3

    const/4 v2, 0x0

    if-nez p3, :cond_2

    iget-object p3, p2, Lg9/f;->m:Ljava/lang/String;

    invoke-static {p1, p3}, Lf9/d;->a(Landroid/content/Context;Ljava/lang/String;)Lg9/e;

    move-result-object p3

    if-eqz p3, :cond_1

    iget-object v3, p2, Lg9/f;->m:Ljava/lang/String;

    invoke-virtual {v1, v3}, Landroid/app/NotificationChannel;->setGroup(Ljava/lang/String;)V

    goto :goto_1

    :cond_1
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "Channel group "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, p2, Lg9/f;->m:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, " does not exist."

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "arguments.invalid.channelGroup."

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v6, p2, Lg9/f;->m:Ljava/lang/String;

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    const-string v6, "ChannelManager"

    const-string v7, "INVALID_ARGUMENTS"

    invoke-virtual {v3, v6, v7, v4, v5}, Lb9/b;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    :cond_2
    move-object p3, v2

    :goto_1
    if-eqz p3, :cond_3

    iget-object p3, p2, Lg9/f;->m:Ljava/lang/String;

    invoke-virtual {v1, p3}, Landroid/app/NotificationChannel;->setGroup(Ljava/lang/String;)V

    :cond_3
    iget-object p3, p2, Lg9/f;->o:Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p3

    if-eqz p3, :cond_4

    new-instance p3, Landroid/media/AudioAttributes$Builder;

    invoke-direct {p3}, Landroid/media/AudioAttributes$Builder;-><init>()V

    const/4 v2, 0x4

    invoke-virtual {p3, v2}, Landroid/media/AudioAttributes$Builder;->setContentType(I)Landroid/media/AudioAttributes$Builder;

    move-result-object p3

    const/4 v2, 0x5

    invoke-virtual {p3, v2}, Landroid/media/AudioAttributes$Builder;->setUsage(I)Landroid/media/AudioAttributes$Builder;

    move-result-object p3

    invoke-virtual {p3}, Landroid/media/AudioAttributes$Builder;->build()Landroid/media/AudioAttributes;

    move-result-object p3

    iget-object v2, p2, Lg9/f;->q:Lme/carda/awesome_notifications/core/enumerators/b;

    iget-object v3, p2, Lg9/f;->p:Ljava/lang/String;

    invoke-virtual {p0, p1, v2, v3}, Lf9/e;->m(Landroid/content/Context;Lme/carda/awesome_notifications/core/enumerators/b;Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    invoke-virtual {v1, p1, p3}, Landroid/app/NotificationChannel;->setSound(Landroid/net/Uri;Landroid/media/AudioAttributes;)V

    goto :goto_2

    :cond_4
    invoke-virtual {v1, v2, v2}, Landroid/app/NotificationChannel;->setSound(Landroid/net/Uri;Landroid/media/AudioAttributes;)V

    :goto_2
    invoke-static {}, Lk9/c;->a()Lk9/c;

    move-result-object p1

    iget-object p3, p2, Lg9/f;->r:Ljava/lang/Boolean;

    invoke-virtual {p1, p3}, Lk9/c;->b(Ljava/lang/Boolean;)Z

    move-result p1

    invoke-virtual {v1, p1}, Landroid/app/NotificationChannel;->enableVibration(Z)V

    iget-object p1, p2, Lg9/f;->s:[J

    if-eqz p1, :cond_5

    array-length p3, p1

    if-lez p3, :cond_5

    invoke-virtual {v1, p1}, Landroid/app/NotificationChannel;->setVibrationPattern([J)V

    :cond_5
    invoke-static {}, Lk9/c;->a()Lk9/c;

    move-result-object p1

    iget-object p3, p2, Lg9/f;->t:Ljava/lang/Boolean;

    invoke-virtual {p1, p3}, Lk9/c;->b(Ljava/lang/Boolean;)Z

    move-result p1

    invoke-virtual {v1, p1}, Landroid/app/NotificationChannel;->enableLights(Z)V

    if-eqz p1, :cond_6

    iget-object p1, p2, Lg9/f;->u:Ljava/lang/Integer;

    if-eqz p1, :cond_6

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    invoke-virtual {v1, p1}, Landroid/app/NotificationChannel;->setLightColor(I)V

    :cond_6
    iget-object p1, p2, Lg9/f;->F:Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_7

    const/4 p1, 0x1

    invoke-virtual {v1, p1}, Landroid/app/NotificationChannel;->setBypassDnd(Z)V

    :cond_7
    invoke-static {}, Lk9/c;->a()Lk9/c;

    move-result-object p1

    iget-object p2, p2, Lg9/f;->l:Ljava/lang/Boolean;

    invoke-virtual {p1, p2}, Lk9/c;->b(Ljava/lang/Boolean;)Z

    move-result p1

    invoke-virtual {v1, p1}, Landroid/app/NotificationChannel;->setShowBadge(Z)V

    invoke-static {v0, v1}, Landroidx/core/app/l1;->a(Landroid/app/NotificationManager;Landroid/app/NotificationChannel;)V

    return-void
.end method

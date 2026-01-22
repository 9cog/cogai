.class public Lk9/a;
.super Lk9/m;
.source "SourceFile"


# static fields
.field protected static b:Lk9/a;


# direct methods
.method protected constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lk9/m;-><init>()V

    return-void
.end method

.method public static f()Lk9/a;
    .locals 1

    sget-object v0, Lk9/a;->b:Lk9/a;

    if-nez v0, :cond_0

    new-instance v0, Lk9/a;

    invoke-direct {v0}, Lk9/a;-><init>()V

    sput-object v0, Lk9/a;->b:Lk9/a;

    :cond_0
    sget-object v0, Lk9/a;->b:Lk9/a;

    return-object v0
.end method

.method private h(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/Boolean;
    .locals 0

    if-eqz p2, :cond_1

    invoke-virtual {p0, p1, p2}, Lk9/a;->e(Landroid/content/Context;Ljava/lang/String;)I

    move-result p1

    if-lez p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :cond_1
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object p1
.end method


# virtual methods
.method public e(Landroid/content/Context;Ljava/lang/String;)I
    .locals 5

    invoke-virtual {p0, p2}, Lk9/m;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    const-string v0, "\\/"

    invoke-virtual {p2, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p2

    const/4 v0, 0x0

    :try_start_0
    aget-object v1, p2, v0

    const/4 v2, 0x1

    aget-object p2, p2, v2

    const-string v3, "res_%1s"

    new-array v2, v2, [Ljava/lang/Object;

    aput-object p2, v2, v0

    invoke-static {v3, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    invoke-static {p1}, Lt8/a;->K(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v2, v1, v4}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v2

    if-nez v2, :cond_0

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-static {p1}, Lt8/a;->K(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v2, p2, v1, p1}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :cond_0
    return v2

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    return v0
.end method

.method public g(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/Boolean;
    .locals 1

    if-eqz p2, :cond_3

    const-string v0, "^resource?:\\/\\/"

    invoke-virtual {p0, v0, p2}, Lk9/m;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-direct {p0, p1, p2}, Lk9/a;->h(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :cond_0
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const-string v0, "^((http|https):\\/\\/)(www\\.)?[a-zA-Z0-9@:%.\\-_\\\\+~#?&\\/\\/=]{2,2048}\\.[a-z]{2,6}\\b([-a-zA-Z0-9@:%.\\-_\\\\+~#?&\\/=]*)$"

    invoke-virtual {p0, v0, p2, p1}, Lk9/m;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_1

    return-object p1

    :cond_1
    const-string v0, "^file?:\\/\\/"

    invoke-virtual {p0, v0, p2}, Lk9/m;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_2

    return-object p1

    :cond_2
    const-string v0, "^asset?:\\/\\/"

    invoke-virtual {p0, v0, p2}, Lk9/m;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-eqz p2, :cond_3

    return-object p1

    :cond_3
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object p1
.end method

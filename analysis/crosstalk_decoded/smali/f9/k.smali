.class public Lf9/k;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static a:Lf9/k;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a()Lf9/k;
    .locals 1

    sget-object v0, Lf9/k;->a:Lf9/k;

    if-nez v0, :cond_0

    new-instance v0, Lf9/k;

    invoke-direct {v0}, Lf9/k;-><init>()V

    sput-object v0, Lf9/k;->a:Lf9/k;

    :cond_0
    sget-object v0, Lf9/k;->a:Lf9/k;

    return-object v0
.end method


# virtual methods
.method public b(Landroid/content/Context;)Ljava/lang/String;
    .locals 5

    const/4 v0, 0x0

    :try_start_0
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v1

    iget-object v1, v1, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    invoke-virtual {v1}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v0

    invoke-static {p1}, Lz8/g;->n(Landroid/content/Context;)Lz8/g;

    move-result-object v1

    const-string v2, "localization"

    const-string v3, "languageCode"

    invoke-virtual {v1, p1, v2, v3, v0}, Lz8/g;->v(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string v1, "LocalizationManager"

    const-string v2, "INSUFFICIENT_PERMISSIONS"

    const-string v3, "SQLitePrimitivesDB is not available"

    const-string v4, "insufficientPermissions.getLocalization"

    invoke-virtual {p1, v1, v2, v3, v4}, Lb9/b;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-object v0
.end method

.method public c(Landroid/content/Context;Ljava/lang/String;)Z
    .locals 3

    if-nez p2, :cond_0

    :try_start_0
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    invoke-virtual {p2}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object p2

    iget-object p2, p2, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    invoke-virtual {p2}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object p2

    :cond_0
    invoke-static {p1}, Lz8/g;->n(Landroid/content/Context;)Lz8/g;

    move-result-object v0

    const-string v1, "localization"

    const-string v2, "languageCode"

    invoke-virtual {p2}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0, p1, v1, v2, p2}, Lz8/g;->O(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    const/4 p1, 0x1

    return p1

    :catch_0
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string p2, "LocalizationManager"

    const-string v0, "INSUFFICIENT_PERMISSIONS"

    const-string v1, "SQLitePrimitivesDB is not available"

    const-string v2, "insufficientPermissions.setLocalization"

    invoke-virtual {p1, p2, v0, v1, v2}, Lb9/b;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const/4 p1, 0x0

    return p1
.end method

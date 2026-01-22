.class public final Lnfg;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljio;


# instance fields
.field private final a:Ljin;

.field private b:Lnku;


# direct methods
.method public constructor <init>(Ljin;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lnku;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Lnku;-><init>([B)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lnfg;->b:Lnku;

    .line 11
    .line 12
    iput-object p1, p0, Lnfg;->a:Ljin;

    .line 13
    .line 14
    return-void
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final bridge synthetic a()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lnfg;->b:Lnku;

    .line 2
    .line 3
    new-instance v1, Lnku;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, v2}, Lnku;-><init>([B)V

    .line 7
    .line 8
    .line 9
    iput-object v1, p0, Lnfg;->b:Lnku;

    .line 10
    .line 11
    return-object v0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final b()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "PluginApplication"

    .line 2
    .line 3
    return-object p0
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final c()[Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "PluginApplication__enable_plugin_application"

    .line 2
    .line 3
    filled-new-array {p0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final bridge synthetic d()V
    .locals 3

    .line 1
    iget-object v0, p0, Lnfg;->a:Ljin;

    .line 2
    .line 3
    iget-object p0, p0, Lnfg;->b:Lnku;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    const-string v2, "PluginApplication__enable_plugin_application"

    .line 7
    .line 8
    invoke-interface {v0, v2, v1}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    iput-boolean v0, p0, Lnku;->a:Z

    .line 13
    .line 14
    return-void
    .line 15
    .line 16
    .line 17
    .line 18
.end method

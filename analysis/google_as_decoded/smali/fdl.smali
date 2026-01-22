.class final synthetic Lfdl;
.super Logr;
.source "PG"


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 6

    .line 1
    const-class v2, Lfcv;

    .line 2
    .line 3
    const-string v4, "getPinnedAppsForWorkspaceZero()Ljava/util/Set;"

    .line 4
    .line 5
    const/4 v5, 0x0

    .line 6
    const-string v3, "pinnedAppsForWorkspaceZero"

    .line 7
    .line 8
    move-object v0, p0

    .line 9
    move-object v1, p1

    .line 10
    invoke-direct/range {v0 .. v5}, Logr;-><init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 11
    .line 12
    .line 13
    return-void
    .line 14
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
.method public final b()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lfdl;->c:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lfcv;

    .line 4
    .line 5
    invoke-interface {p0}, Lfcv;->d()Ljava/util/Set;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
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

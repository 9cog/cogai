.class public final Ljjs;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljjn;


# instance fields
.field public final a:Ljje;

.field public final b:Ljava/util/Map;

.field public final c:Ljava/util/Set;

.field public d:Lkzi;

.field public e:Lkzi;

.field public f:Lkzi;

.field public final g:Lmns;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Ljje;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Ljjs;->b:Ljava/util/Map;

    .line 3
    sget-object v0, Lbjj;->a:Lbjj;

    .line 4
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    move-result-object v0

    iput-object v0, p0, Ljjs;->g:Lmns;

    new-instance v0, Ljava/util/HashSet;

    .line 5
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, Ljjs;->c:Ljava/util/Set;

    sget-object v0, Lkyi;->a:Lkyi;

    iput-object v0, p0, Ljjs;->d:Lkzi;

    iput-object v0, p0, Ljjs;->e:Lkzi;

    iput-object v0, p0, Ljjs;->f:Lkzi;

    iput-object p1, p0, Ljjs;->a:Ljje;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Boolean;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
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

.method public final b()Ljjs;
    .locals 0

    .line 1
    return-object p0
    .line 2
    .line 3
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

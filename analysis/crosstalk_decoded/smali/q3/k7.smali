.class final Lq3/k7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le5/d;


# static fields
.field static final a:Lq3/k7;

.field private static final b:Le5/c;

.field private static final c:Le5/c;

.field private static final d:Le5/c;

.field private static final e:Le5/c;

.field private static final f:Le5/c;

.field private static final g:Le5/c;

.field private static final h:Le5/c;

.field private static final i:Le5/c;

.field private static final j:Le5/c;

.field private static final k:Le5/c;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lq3/k7;

    invoke-direct {v0}, Lq3/k7;-><init>()V

    sput-object v0, Lq3/k7;->a:Lq3/k7;

    const-string v0, "durationMs"

    invoke-static {v0}, Le5/c;->a(Ljava/lang/String;)Le5/c$b;

    move-result-object v0

    new-instance v1, Lq3/n2;

    invoke-direct {v1}, Lq3/n2;-><init>()V

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, Lq3/n2;->a(I)Lq3/n2;

    invoke-virtual {v1}, Lq3/n2;->b()Lq3/r2;

    move-result-object v1

    invoke-virtual {v0, v1}, Le5/c$b;->b(Ljava/lang/annotation/Annotation;)Le5/c$b;

    move-result-object v0

    invoke-virtual {v0}, Le5/c$b;->a()Le5/c;

    move-result-object v0

    sput-object v0, Lq3/k7;->b:Le5/c;

    const-string v0, "errorCode"

    invoke-static {v0}, Le5/c;->a(Ljava/lang/String;)Le5/c$b;

    move-result-object v0

    new-instance v1, Lq3/n2;

    invoke-direct {v1}, Lq3/n2;-><init>()V

    const/4 v2, 0x2

    invoke-virtual {v1, v2}, Lq3/n2;->a(I)Lq3/n2;

    invoke-virtual {v1}, Lq3/n2;->b()Lq3/r2;

    move-result-object v1

    invoke-virtual {v0, v1}, Le5/c$b;->b(Ljava/lang/annotation/Annotation;)Le5/c$b;

    move-result-object v0

    invoke-virtual {v0}, Le5/c$b;->a()Le5/c;

    move-result-object v0

    sput-object v0, Lq3/k7;->c:Le5/c;

    const-string v0, "isColdCall"

    invoke-static {v0}, Le5/c;->a(Ljava/lang/String;)Le5/c$b;

    move-result-object v0

    new-instance v1, Lq3/n2;

    invoke-direct {v1}, Lq3/n2;-><init>()V

    const/4 v2, 0x3

    invoke-virtual {v1, v2}, Lq3/n2;->a(I)Lq3/n2;

    invoke-virtual {v1}, Lq3/n2;->b()Lq3/r2;

    move-result-object v1

    invoke-virtual {v0, v1}, Le5/c$b;->b(Ljava/lang/annotation/Annotation;)Le5/c$b;

    move-result-object v0

    invoke-virtual {v0}, Le5/c$b;->a()Le5/c;

    move-result-object v0

    sput-object v0, Lq3/k7;->d:Le5/c;

    const-string v0, "autoManageModelOnBackground"

    invoke-static {v0}, Le5/c;->a(Ljava/lang/String;)Le5/c$b;

    move-result-object v0

    new-instance v1, Lq3/n2;

    invoke-direct {v1}, Lq3/n2;-><init>()V

    const/4 v2, 0x4

    invoke-virtual {v1, v2}, Lq3/n2;->a(I)Lq3/n2;

    invoke-virtual {v1}, Lq3/n2;->b()Lq3/r2;

    move-result-object v1

    invoke-virtual {v0, v1}, Le5/c$b;->b(Ljava/lang/annotation/Annotation;)Le5/c$b;

    move-result-object v0

    invoke-virtual {v0}, Le5/c$b;->a()Le5/c;

    move-result-object v0

    sput-object v0, Lq3/k7;->e:Le5/c;

    const-string v0, "autoManageModelOnLowMemory"

    invoke-static {v0}, Le5/c;->a(Ljava/lang/String;)Le5/c$b;

    move-result-object v0

    new-instance v1, Lq3/n2;

    invoke-direct {v1}, Lq3/n2;-><init>()V

    const/4 v2, 0x5

    invoke-virtual {v1, v2}, Lq3/n2;->a(I)Lq3/n2;

    invoke-virtual {v1}, Lq3/n2;->b()Lq3/r2;

    move-result-object v1

    invoke-virtual {v0, v1}, Le5/c$b;->b(Ljava/lang/annotation/Annotation;)Le5/c$b;

    move-result-object v0

    invoke-virtual {v0}, Le5/c$b;->a()Le5/c;

    move-result-object v0

    sput-object v0, Lq3/k7;->f:Le5/c;

    const-string v0, "isNnApiEnabled"

    invoke-static {v0}, Le5/c;->a(Ljava/lang/String;)Le5/c$b;

    move-result-object v0

    new-instance v1, Lq3/n2;

    invoke-direct {v1}, Lq3/n2;-><init>()V

    const/4 v2, 0x6

    invoke-virtual {v1, v2}, Lq3/n2;->a(I)Lq3/n2;

    invoke-virtual {v1}, Lq3/n2;->b()Lq3/r2;

    move-result-object v1

    invoke-virtual {v0, v1}, Le5/c$b;->b(Ljava/lang/annotation/Annotation;)Le5/c$b;

    move-result-object v0

    invoke-virtual {v0}, Le5/c$b;->a()Le5/c;

    move-result-object v0

    sput-object v0, Lq3/k7;->g:Le5/c;

    const-string v0, "eventsCount"

    invoke-static {v0}, Le5/c;->a(Ljava/lang/String;)Le5/c$b;

    move-result-object v0

    new-instance v1, Lq3/n2;

    invoke-direct {v1}, Lq3/n2;-><init>()V

    const/4 v2, 0x7

    invoke-virtual {v1, v2}, Lq3/n2;->a(I)Lq3/n2;

    invoke-virtual {v1}, Lq3/n2;->b()Lq3/r2;

    move-result-object v1

    invoke-virtual {v0, v1}, Le5/c$b;->b(Ljava/lang/annotation/Annotation;)Le5/c$b;

    move-result-object v0

    invoke-virtual {v0}, Le5/c$b;->a()Le5/c;

    move-result-object v0

    sput-object v0, Lq3/k7;->h:Le5/c;

    const-string v0, "otherErrors"

    invoke-static {v0}, Le5/c;->a(Ljava/lang/String;)Le5/c$b;

    move-result-object v0

    new-instance v1, Lq3/n2;

    invoke-direct {v1}, Lq3/n2;-><init>()V

    const/16 v2, 0x8

    invoke-virtual {v1, v2}, Lq3/n2;->a(I)Lq3/n2;

    invoke-virtual {v1}, Lq3/n2;->b()Lq3/r2;

    move-result-object v1

    invoke-virtual {v0, v1}, Le5/c$b;->b(Ljava/lang/annotation/Annotation;)Le5/c$b;

    move-result-object v0

    invoke-virtual {v0}, Le5/c$b;->a()Le5/c;

    move-result-object v0

    sput-object v0, Lq3/k7;->i:Le5/c;

    const-string v0, "remoteConfigValueForAcceleration"

    invoke-static {v0}, Le5/c;->a(Ljava/lang/String;)Le5/c$b;

    move-result-object v0

    new-instance v1, Lq3/n2;

    invoke-direct {v1}, Lq3/n2;-><init>()V

    const/16 v2, 0x9

    invoke-virtual {v1, v2}, Lq3/n2;->a(I)Lq3/n2;

    invoke-virtual {v1}, Lq3/n2;->b()Lq3/r2;

    move-result-object v1

    invoke-virtual {v0, v1}, Le5/c$b;->b(Ljava/lang/annotation/Annotation;)Le5/c$b;

    move-result-object v0

    invoke-virtual {v0}, Le5/c$b;->a()Le5/c;

    move-result-object v0

    sput-object v0, Lq3/k7;->j:Le5/c;

    const-string v0, "isAccelerated"

    invoke-static {v0}, Le5/c;->a(Ljava/lang/String;)Le5/c$b;

    move-result-object v0

    new-instance v1, Lq3/n2;

    invoke-direct {v1}, Lq3/n2;-><init>()V

    const/16 v2, 0xa

    invoke-virtual {v1, v2}, Lq3/n2;->a(I)Lq3/n2;

    invoke-virtual {v1}, Lq3/n2;->b()Lq3/r2;

    move-result-object v1

    invoke-virtual {v0, v1}, Le5/c$b;->b(Ljava/lang/annotation/Annotation;)Le5/c$b;

    move-result-object v0

    invoke-virtual {v0}, Le5/c$b;->a()Le5/c;

    move-result-object v0

    sput-object v0, Lq3/k7;->k:Le5/c;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final bridge synthetic a(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 2

    check-cast p1, Lq3/rc;

    check-cast p2, Le5/e;

    sget-object v0, Lq3/k7;->b:Le5/c;

    invoke-virtual {p1}, Lq3/rc;->e()Ljava/lang/Long;

    move-result-object v1

    invoke-interface {p2, v0, v1}, Le5/e;->b(Le5/c;Ljava/lang/Object;)Le5/e;

    sget-object v0, Lq3/k7;->c:Le5/c;

    invoke-virtual {p1}, Lq3/rc;->a()Lq3/dd;

    move-result-object v1

    invoke-interface {p2, v0, v1}, Le5/e;->b(Le5/c;Ljava/lang/Object;)Le5/e;

    sget-object v0, Lq3/k7;->d:Le5/c;

    invoke-virtual {p1}, Lq3/rc;->d()Ljava/lang/Boolean;

    move-result-object v1

    invoke-interface {p2, v0, v1}, Le5/e;->b(Le5/c;Ljava/lang/Object;)Le5/e;

    sget-object v0, Lq3/k7;->e:Le5/c;

    invoke-virtual {p1}, Lq3/rc;->b()Ljava/lang/Boolean;

    move-result-object v1

    invoke-interface {p2, v0, v1}, Le5/e;->b(Le5/c;Ljava/lang/Object;)Le5/e;

    sget-object v0, Lq3/k7;->f:Le5/c;

    invoke-virtual {p1}, Lq3/rc;->c()Ljava/lang/Boolean;

    move-result-object p1

    invoke-interface {p2, v0, p1}, Le5/e;->b(Le5/c;Ljava/lang/Object;)Le5/e;

    sget-object p1, Lq3/k7;->g:Le5/c;

    const/4 v0, 0x0

    invoke-interface {p2, p1, v0}, Le5/e;->b(Le5/c;Ljava/lang/Object;)Le5/e;

    sget-object p1, Lq3/k7;->h:Le5/c;

    invoke-interface {p2, p1, v0}, Le5/e;->b(Le5/c;Ljava/lang/Object;)Le5/e;

    sget-object p1, Lq3/k7;->i:Le5/c;

    invoke-interface {p2, p1, v0}, Le5/e;->b(Le5/c;Ljava/lang/Object;)Le5/e;

    sget-object p1, Lq3/k7;->j:Le5/c;

    invoke-interface {p2, p1, v0}, Le5/e;->b(Le5/c;Ljava/lang/Object;)Le5/e;

    sget-object p1, Lq3/k7;->k:Le5/c;

    invoke-interface {p2, p1, v0}, Le5/e;->b(Le5/c;Ljava/lang/Object;)Le5/e;

    return-void
.end method

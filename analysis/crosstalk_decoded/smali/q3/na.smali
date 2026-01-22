.class final Lq3/na;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le5/d;


# static fields
.field static final a:Lq3/na;

.field private static final b:Le5/c;

.field private static final c:Le5/c;

.field private static final d:Le5/c;

.field private static final e:Le5/c;

.field private static final f:Le5/c;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lq3/na;

    invoke-direct {v0}, Lq3/na;-><init>()V

    sput-object v0, Lq3/na;->a:Lq3/na;

    const-string v0, "xMin"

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

    sput-object v0, Lq3/na;->b:Le5/c;

    const-string v0, "yMin"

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

    sput-object v0, Lq3/na;->c:Le5/c;

    const-string v0, "xMax"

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

    sput-object v0, Lq3/na;->d:Le5/c;

    const-string v0, "yMax"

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

    sput-object v0, Lq3/na;->e:Le5/c;

    const-string v0, "confidenceScore"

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

    sput-object v0, Lq3/na;->f:Le5/c;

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

    check-cast p1, Lq3/yf;

    check-cast p2, Le5/e;

    sget-object v0, Lq3/na;->b:Le5/c;

    invoke-virtual {p1}, Lq3/yf;->c()Ljava/lang/Float;

    move-result-object v1

    invoke-interface {p2, v0, v1}, Le5/e;->b(Le5/c;Ljava/lang/Object;)Le5/e;

    sget-object v0, Lq3/na;->c:Le5/c;

    invoke-virtual {p1}, Lq3/yf;->e()Ljava/lang/Float;

    move-result-object v1

    invoke-interface {p2, v0, v1}, Le5/e;->b(Le5/c;Ljava/lang/Object;)Le5/e;

    sget-object v0, Lq3/na;->d:Le5/c;

    invoke-virtual {p1}, Lq3/yf;->b()Ljava/lang/Float;

    move-result-object v1

    invoke-interface {p2, v0, v1}, Le5/e;->b(Le5/c;Ljava/lang/Object;)Le5/e;

    sget-object v0, Lq3/na;->e:Le5/c;

    invoke-virtual {p1}, Lq3/yf;->d()Ljava/lang/Float;

    move-result-object v1

    invoke-interface {p2, v0, v1}, Le5/e;->b(Le5/c;Ljava/lang/Object;)Le5/e;

    sget-object v0, Lq3/na;->f:Le5/c;

    invoke-virtual {p1}, Lq3/yf;->a()Ljava/lang/Float;

    move-result-object p1

    invoke-interface {p2, v0, p1}, Le5/e;->b(Le5/c;Ljava/lang/Object;)Le5/e;

    return-void
.end method

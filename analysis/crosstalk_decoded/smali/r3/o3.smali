.class final Lr3/o3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le5/d;


# static fields
.field static final a:Lr3/o3;

.field private static final b:Le5/c;

.field private static final c:Le5/c;

.field private static final d:Le5/c;

.field private static final e:Le5/c;

.field private static final f:Le5/c;

.field private static final g:Le5/c;

.field private static final h:Le5/c;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lr3/o3;

    invoke-direct {v0}, Lr3/o3;-><init>()V

    sput-object v0, Lr3/o3;->a:Lr3/o3;

    const-string v0, "durationMs"

    invoke-static {v0}, Le5/c;->a(Ljava/lang/String;)Le5/c$b;

    move-result-object v0

    new-instance v1, Lr3/f;

    invoke-direct {v1}, Lr3/f;-><init>()V

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, Lr3/f;->a(I)Lr3/f;

    invoke-virtual {v1}, Lr3/f;->b()Lr3/j;

    move-result-object v1

    invoke-virtual {v0, v1}, Le5/c$b;->b(Ljava/lang/annotation/Annotation;)Le5/c$b;

    move-result-object v0

    invoke-virtual {v0}, Le5/c$b;->a()Le5/c;

    move-result-object v0

    sput-object v0, Lr3/o3;->b:Le5/c;

    const-string v0, "imageSource"

    invoke-static {v0}, Le5/c;->a(Ljava/lang/String;)Le5/c$b;

    move-result-object v0

    new-instance v1, Lr3/f;

    invoke-direct {v1}, Lr3/f;-><init>()V

    const/4 v2, 0x2

    invoke-virtual {v1, v2}, Lr3/f;->a(I)Lr3/f;

    invoke-virtual {v1}, Lr3/f;->b()Lr3/j;

    move-result-object v1

    invoke-virtual {v0, v1}, Le5/c$b;->b(Ljava/lang/annotation/Annotation;)Le5/c$b;

    move-result-object v0

    invoke-virtual {v0}, Le5/c$b;->a()Le5/c;

    move-result-object v0

    sput-object v0, Lr3/o3;->c:Le5/c;

    const-string v0, "imageFormat"

    invoke-static {v0}, Le5/c;->a(Ljava/lang/String;)Le5/c$b;

    move-result-object v0

    new-instance v1, Lr3/f;

    invoke-direct {v1}, Lr3/f;-><init>()V

    const/4 v2, 0x3

    invoke-virtual {v1, v2}, Lr3/f;->a(I)Lr3/f;

    invoke-virtual {v1}, Lr3/f;->b()Lr3/j;

    move-result-object v1

    invoke-virtual {v0, v1}, Le5/c$b;->b(Ljava/lang/annotation/Annotation;)Le5/c$b;

    move-result-object v0

    invoke-virtual {v0}, Le5/c$b;->a()Le5/c;

    move-result-object v0

    sput-object v0, Lr3/o3;->d:Le5/c;

    const-string v0, "imageByteSize"

    invoke-static {v0}, Le5/c;->a(Ljava/lang/String;)Le5/c$b;

    move-result-object v0

    new-instance v1, Lr3/f;

    invoke-direct {v1}, Lr3/f;-><init>()V

    const/4 v2, 0x4

    invoke-virtual {v1, v2}, Lr3/f;->a(I)Lr3/f;

    invoke-virtual {v1}, Lr3/f;->b()Lr3/j;

    move-result-object v1

    invoke-virtual {v0, v1}, Le5/c$b;->b(Ljava/lang/annotation/Annotation;)Le5/c$b;

    move-result-object v0

    invoke-virtual {v0}, Le5/c$b;->a()Le5/c;

    move-result-object v0

    sput-object v0, Lr3/o3;->e:Le5/c;

    const-string v0, "imageWidth"

    invoke-static {v0}, Le5/c;->a(Ljava/lang/String;)Le5/c$b;

    move-result-object v0

    new-instance v1, Lr3/f;

    invoke-direct {v1}, Lr3/f;-><init>()V

    const/4 v2, 0x5

    invoke-virtual {v1, v2}, Lr3/f;->a(I)Lr3/f;

    invoke-virtual {v1}, Lr3/f;->b()Lr3/j;

    move-result-object v1

    invoke-virtual {v0, v1}, Le5/c$b;->b(Ljava/lang/annotation/Annotation;)Le5/c$b;

    move-result-object v0

    invoke-virtual {v0}, Le5/c$b;->a()Le5/c;

    move-result-object v0

    sput-object v0, Lr3/o3;->f:Le5/c;

    const-string v0, "imageHeight"

    invoke-static {v0}, Le5/c;->a(Ljava/lang/String;)Le5/c$b;

    move-result-object v0

    new-instance v1, Lr3/f;

    invoke-direct {v1}, Lr3/f;-><init>()V

    const/4 v2, 0x6

    invoke-virtual {v1, v2}, Lr3/f;->a(I)Lr3/f;

    invoke-virtual {v1}, Lr3/f;->b()Lr3/j;

    move-result-object v1

    invoke-virtual {v0, v1}, Le5/c$b;->b(Ljava/lang/annotation/Annotation;)Le5/c$b;

    move-result-object v0

    invoke-virtual {v0}, Le5/c$b;->a()Le5/c;

    move-result-object v0

    sput-object v0, Lr3/o3;->g:Le5/c;

    const-string v0, "rotationDegrees"

    invoke-static {v0}, Le5/c;->a(Ljava/lang/String;)Le5/c$b;

    move-result-object v0

    new-instance v1, Lr3/f;

    invoke-direct {v1}, Lr3/f;-><init>()V

    const/4 v2, 0x7

    invoke-virtual {v1, v2}, Lr3/f;->a(I)Lr3/f;

    invoke-virtual {v1}, Lr3/f;->b()Lr3/j;

    move-result-object v1

    invoke-virtual {v0, v1}, Le5/c$b;->b(Ljava/lang/annotation/Annotation;)Le5/c$b;

    move-result-object v0

    invoke-virtual {v0}, Le5/c$b;->a()Le5/c;

    move-result-object v0

    sput-object v0, Lr3/o3;->h:Le5/c;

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

    check-cast p1, Lr3/z7;

    check-cast p2, Le5/e;

    sget-object v0, Lr3/o3;->b:Le5/c;

    invoke-virtual {p1}, Lr3/z7;->g()Ljava/lang/Long;

    move-result-object v1

    invoke-interface {p2, v0, v1}, Le5/e;->b(Le5/c;Ljava/lang/Object;)Le5/e;

    sget-object v0, Lr3/o3;->c:Le5/c;

    invoke-virtual {p1}, Lr3/z7;->b()Lr3/x7;

    move-result-object v1

    invoke-interface {p2, v0, v1}, Le5/e;->b(Le5/c;Ljava/lang/Object;)Le5/e;

    sget-object v0, Lr3/o3;->d:Le5/c;

    invoke-virtual {p1}, Lr3/z7;->a()Lr3/r7;

    move-result-object v1

    invoke-interface {p2, v0, v1}, Le5/e;->b(Le5/c;Ljava/lang/Object;)Le5/e;

    sget-object v0, Lr3/o3;->e:Le5/c;

    invoke-virtual {p1}, Lr3/z7;->c()Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {p2, v0, v1}, Le5/e;->b(Le5/c;Ljava/lang/Object;)Le5/e;

    sget-object v0, Lr3/o3;->f:Le5/c;

    invoke-virtual {p1}, Lr3/z7;->e()Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {p2, v0, v1}, Le5/e;->b(Le5/c;Ljava/lang/Object;)Le5/e;

    sget-object v0, Lr3/o3;->g:Le5/c;

    invoke-virtual {p1}, Lr3/z7;->d()Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {p2, v0, v1}, Le5/e;->b(Le5/c;Ljava/lang/Object;)Le5/e;

    sget-object v0, Lr3/o3;->h:Le5/c;

    invoke-virtual {p1}, Lr3/z7;->f()Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {p2, v0, p1}, Le5/e;->b(Le5/c;Ljava/lang/Object;)Le5/e;

    return-void
.end method

.class final Lr3/s5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le5/d;


# static fields
.field static final a:Lr3/s5;

.field private static final b:Le5/c;

.field private static final c:Le5/c;

.field private static final d:Le5/c;

.field private static final e:Le5/c;

.field private static final f:Le5/c;

.field private static final g:Le5/c;

.field private static final h:Le5/c;

.field private static final i:Le5/c;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lr3/s5;

    invoke-direct {v0}, Lr3/s5;-><init>()V

    sput-object v0, Lr3/s5;->a:Lr3/s5;

    const-string v0, "inferenceCommonLogEvent"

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

    sput-object v0, Lr3/s5;->b:Le5/c;

    const-string v0, "options"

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

    sput-object v0, Lr3/s5;->c:Le5/c;

    const-string v0, "inputLength"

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

    sput-object v0, Lr3/s5;->d:Le5/c;

    const-string v0, "outputLength"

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

    sput-object v0, Lr3/s5;->e:Le5/c;

    const-string v0, "loadDictionaryErrorCode"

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

    sput-object v0, Lr3/s5;->f:Le5/c;

    const-string v0, "translateResultStatusCode"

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

    sput-object v0, Lr3/s5;->g:Le5/c;

    const-string v0, "status"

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

    sput-object v0, Lr3/s5;->h:Le5/c;

    const-string v0, "downloadHttpResponseCode"

    invoke-static {v0}, Le5/c;->a(Ljava/lang/String;)Le5/c$b;

    move-result-object v0

    new-instance v1, Lr3/f;

    invoke-direct {v1}, Lr3/f;-><init>()V

    const/16 v2, 0x8

    invoke-virtual {v1, v2}, Lr3/f;->a(I)Lr3/f;

    invoke-virtual {v1}, Lr3/f;->b()Lr3/j;

    move-result-object v1

    invoke-virtual {v0, v1}, Le5/c$b;->b(Ljava/lang/annotation/Annotation;)Le5/c$b;

    move-result-object v0

    invoke-virtual {v0}, Le5/c$b;->a()Le5/c;

    move-result-object v0

    sput-object v0, Lr3/s5;->i:Le5/c;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final bridge synthetic a(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Lr3/ea;

    check-cast p2, Le5/e;

    const/4 p1, 0x0

    throw p1
.end method

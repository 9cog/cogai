.class final Lr3/w5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le5/d;


# static fields
.field static final a:Lr3/w5;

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

.field private static final l:Le5/c;

.field private static final m:Le5/c;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lr3/w5;

    invoke-direct {v0}, Lr3/w5;-><init>()V

    sput-object v0, Lr3/w5;->a:Lr3/w5;

    const-string v0, "deviceInfo"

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

    sput-object v0, Lr3/w5;->b:Le5/c;

    const-string v0, "nnapiInfo"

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

    sput-object v0, Lr3/w5;->c:Le5/c;

    const-string v0, "gpuInfo"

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

    sput-object v0, Lr3/w5;->d:Le5/c;

    const-string v0, "pipelineIdentifier"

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

    sput-object v0, Lr3/w5;->e:Le5/c;

    const-string v0, "acceptedConfigurations"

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

    sput-object v0, Lr3/w5;->f:Le5/c;

    const-string v0, "action"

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

    sput-object v0, Lr3/w5;->g:Le5/c;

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

    sput-object v0, Lr3/w5;->h:Le5/c;

    const-string v0, "customErrors"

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

    sput-object v0, Lr3/w5;->i:Le5/c;

    const-string v0, "benchmarkStatus"

    invoke-static {v0}, Le5/c;->a(Ljava/lang/String;)Le5/c$b;

    move-result-object v0

    new-instance v1, Lr3/f;

    invoke-direct {v1}, Lr3/f;-><init>()V

    const/16 v2, 0x9

    invoke-virtual {v1, v2}, Lr3/f;->a(I)Lr3/f;

    invoke-virtual {v1}, Lr3/f;->b()Lr3/j;

    move-result-object v1

    invoke-virtual {v0, v1}, Le5/c$b;->b(Ljava/lang/annotation/Annotation;)Le5/c$b;

    move-result-object v0

    invoke-virtual {v0}, Le5/c$b;->a()Le5/c;

    move-result-object v0

    sput-object v0, Lr3/w5;->j:Le5/c;

    const-string v0, "validationTestResult"

    invoke-static {v0}, Le5/c;->a(Ljava/lang/String;)Le5/c$b;

    move-result-object v0

    new-instance v1, Lr3/f;

    invoke-direct {v1}, Lr3/f;-><init>()V

    const/16 v2, 0xa

    invoke-virtual {v1, v2}, Lr3/f;->a(I)Lr3/f;

    invoke-virtual {v1}, Lr3/f;->b()Lr3/j;

    move-result-object v1

    invoke-virtual {v0, v1}, Le5/c$b;->b(Ljava/lang/annotation/Annotation;)Le5/c$b;

    move-result-object v0

    invoke-virtual {v0}, Le5/c$b;->a()Le5/c;

    move-result-object v0

    sput-object v0, Lr3/w5;->k:Le5/c;

    const-string v0, "timestampUs"

    invoke-static {v0}, Le5/c;->a(Ljava/lang/String;)Le5/c$b;

    move-result-object v0

    new-instance v1, Lr3/f;

    invoke-direct {v1}, Lr3/f;-><init>()V

    const/16 v2, 0xb

    invoke-virtual {v1, v2}, Lr3/f;->a(I)Lr3/f;

    invoke-virtual {v1}, Lr3/f;->b()Lr3/j;

    move-result-object v1

    invoke-virtual {v0, v1}, Le5/c$b;->b(Ljava/lang/annotation/Annotation;)Le5/c$b;

    move-result-object v0

    invoke-virtual {v0}, Le5/c$b;->a()Le5/c;

    move-result-object v0

    sput-object v0, Lr3/w5;->l:Le5/c;

    const-string v0, "elapsedUs"

    invoke-static {v0}, Le5/c;->a(Ljava/lang/String;)Le5/c$b;

    move-result-object v0

    new-instance v1, Lr3/f;

    invoke-direct {v1}, Lr3/f;-><init>()V

    const/16 v2, 0xc

    invoke-virtual {v1, v2}, Lr3/f;->a(I)Lr3/f;

    invoke-virtual {v1}, Lr3/f;->b()Lr3/j;

    move-result-object v1

    invoke-virtual {v0, v1}, Le5/c$b;->b(Ljava/lang/annotation/Annotation;)Le5/c$b;

    move-result-object v0

    invoke-virtual {v0}, Le5/c$b;->a()Le5/c;

    move-result-object v0

    sput-object v0, Lr3/w5;->m:Le5/c;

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

    check-cast p1, Lr3/ab;

    check-cast p2, Le5/e;

    const/4 p1, 0x0

    throw p1
.end method

.class final Lr3/b6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le5/d;


# static fields
.field static final a:Lr3/b6;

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

.field private static final n:Le5/c;

.field private static final o:Le5/c;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lr3/b6;

    invoke-direct {v0}, Lr3/b6;-><init>()V

    sput-object v0, Lr3/b6;->a:Lr3/b6;

    const-string v0, "appId"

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

    sput-object v0, Lr3/b6;->b:Le5/c;

    const-string v0, "appVersion"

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

    sput-object v0, Lr3/b6;->c:Le5/c;

    const-string v0, "firebaseProjectId"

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

    sput-object v0, Lr3/b6;->d:Le5/c;

    const-string v0, "mlSdkVersion"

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

    sput-object v0, Lr3/b6;->e:Le5/c;

    const-string v0, "tfliteSchemaVersion"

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

    sput-object v0, Lr3/b6;->f:Le5/c;

    const-string v0, "gcmSenderId"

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

    sput-object v0, Lr3/b6;->g:Le5/c;

    const-string v0, "apiKey"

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

    sput-object v0, Lr3/b6;->h:Le5/c;

    const-string v0, "languages"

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

    sput-object v0, Lr3/b6;->i:Le5/c;

    const-string v0, "mlSdkInstanceId"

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

    sput-object v0, Lr3/b6;->j:Le5/c;

    const-string v0, "isClearcutClient"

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

    sput-object v0, Lr3/b6;->k:Le5/c;

    const-string v0, "isStandaloneMlkit"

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

    sput-object v0, Lr3/b6;->l:Le5/c;

    const-string v0, "isJsonLogging"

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

    sput-object v0, Lr3/b6;->m:Le5/c;

    const-string v0, "buildLevel"

    invoke-static {v0}, Le5/c;->a(Ljava/lang/String;)Le5/c$b;

    move-result-object v0

    new-instance v1, Lr3/f;

    invoke-direct {v1}, Lr3/f;-><init>()V

    const/16 v2, 0xd

    invoke-virtual {v1, v2}, Lr3/f;->a(I)Lr3/f;

    invoke-virtual {v1}, Lr3/f;->b()Lr3/j;

    move-result-object v1

    invoke-virtual {v0, v1}, Le5/c$b;->b(Ljava/lang/annotation/Annotation;)Le5/c$b;

    move-result-object v0

    invoke-virtual {v0}, Le5/c$b;->a()Le5/c;

    move-result-object v0

    sput-object v0, Lr3/b6;->n:Le5/c;

    const-string v0, "optionalModuleVersion"

    invoke-static {v0}, Le5/c;->a(Ljava/lang/String;)Le5/c$b;

    move-result-object v0

    new-instance v1, Lr3/f;

    invoke-direct {v1}, Lr3/f;-><init>()V

    const/16 v2, 0xe

    invoke-virtual {v1, v2}, Lr3/f;->a(I)Lr3/f;

    invoke-virtual {v1}, Lr3/f;->b()Lr3/j;

    move-result-object v1

    invoke-virtual {v0, v1}, Le5/c$b;->b(Ljava/lang/annotation/Annotation;)Le5/c$b;

    move-result-object v0

    invoke-virtual {v0}, Le5/c$b;->a()Le5/c;

    move-result-object v0

    sput-object v0, Lr3/b6;->o:Le5/c;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final bridge synthetic a(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 3

    check-cast p1, Lr3/ma;

    check-cast p2, Le5/e;

    sget-object v0, Lr3/b6;->b:Le5/c;

    invoke-virtual {p1}, Lr3/ma;->g()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p2, v0, v1}, Le5/e;->b(Le5/c;Ljava/lang/Object;)Le5/e;

    sget-object v0, Lr3/b6;->c:Le5/c;

    invoke-virtual {p1}, Lr3/ma;->h()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p2, v0, v1}, Le5/e;->b(Le5/c;Ljava/lang/Object;)Le5/e;

    sget-object v0, Lr3/b6;->d:Le5/c;

    const/4 v1, 0x0

    invoke-interface {p2, v0, v1}, Le5/e;->b(Le5/c;Ljava/lang/Object;)Le5/e;

    sget-object v0, Lr3/b6;->e:Le5/c;

    invoke-virtual {p1}, Lr3/ma;->j()Ljava/lang/String;

    move-result-object v2

    invoke-interface {p2, v0, v2}, Le5/e;->b(Le5/c;Ljava/lang/Object;)Le5/e;

    sget-object v0, Lr3/b6;->f:Le5/c;

    invoke-virtual {p1}, Lr3/ma;->k()Ljava/lang/String;

    move-result-object v2

    invoke-interface {p2, v0, v2}, Le5/e;->b(Le5/c;Ljava/lang/Object;)Le5/e;

    sget-object v0, Lr3/b6;->g:Le5/c;

    invoke-interface {p2, v0, v1}, Le5/e;->b(Le5/c;Ljava/lang/Object;)Le5/e;

    sget-object v0, Lr3/b6;->h:Le5/c;

    invoke-interface {p2, v0, v1}, Le5/e;->b(Le5/c;Ljava/lang/Object;)Le5/e;

    sget-object v0, Lr3/b6;->i:Le5/c;

    invoke-virtual {p1}, Lr3/ma;->a()Lr3/mc;

    move-result-object v1

    invoke-interface {p2, v0, v1}, Le5/e;->b(Le5/c;Ljava/lang/Object;)Le5/e;

    sget-object v0, Lr3/b6;->j:Le5/c;

    invoke-virtual {p1}, Lr3/ma;->i()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p2, v0, v1}, Le5/e;->b(Le5/c;Ljava/lang/Object;)Le5/e;

    sget-object v0, Lr3/b6;->k:Le5/c;

    invoke-virtual {p1}, Lr3/ma;->b()Ljava/lang/Boolean;

    move-result-object v1

    invoke-interface {p2, v0, v1}, Le5/e;->b(Le5/c;Ljava/lang/Object;)Le5/e;

    sget-object v0, Lr3/b6;->l:Le5/c;

    invoke-virtual {p1}, Lr3/ma;->d()Ljava/lang/Boolean;

    move-result-object v1

    invoke-interface {p2, v0, v1}, Le5/e;->b(Le5/c;Ljava/lang/Object;)Le5/e;

    sget-object v0, Lr3/b6;->m:Le5/c;

    invoke-virtual {p1}, Lr3/ma;->c()Ljava/lang/Boolean;

    move-result-object v1

    invoke-interface {p2, v0, v1}, Le5/e;->b(Le5/c;Ljava/lang/Object;)Le5/e;

    sget-object v0, Lr3/b6;->n:Le5/c;

    invoke-virtual {p1}, Lr3/ma;->e()Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {p2, v0, v1}, Le5/e;->b(Le5/c;Ljava/lang/Object;)Le5/e;

    sget-object v0, Lr3/b6;->o:Le5/c;

    invoke-virtual {p1}, Lr3/ma;->f()Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {p2, v0, p1}, Le5/e;->b(Le5/c;Ljava/lang/Object;)Le5/e;

    return-void
.end method

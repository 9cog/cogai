.class public final Li8/y1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:Ln8/h0;

.field public static final b:Ln8/h0;

.field private static final c:Ln8/h0;

.field private static final d:Ln8/h0;

.field private static final e:Ln8/h0;

.field private static final f:Li8/z0;

.field private static final g:Li8/z0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ln8/h0;

    const-string v1, "COMPLETING_ALREADY"

    invoke-direct {v0, v1}, Ln8/h0;-><init>(Ljava/lang/String;)V

    sput-object v0, Li8/y1;->a:Ln8/h0;

    new-instance v0, Ln8/h0;

    const-string v1, "COMPLETING_WAITING_CHILDREN"

    invoke-direct {v0, v1}, Ln8/h0;-><init>(Ljava/lang/String;)V

    sput-object v0, Li8/y1;->b:Ln8/h0;

    new-instance v0, Ln8/h0;

    const-string v1, "COMPLETING_RETRY"

    invoke-direct {v0, v1}, Ln8/h0;-><init>(Ljava/lang/String;)V

    sput-object v0, Li8/y1;->c:Ln8/h0;

    new-instance v0, Ln8/h0;

    const-string v1, "TOO_LATE_TO_CANCEL"

    invoke-direct {v0, v1}, Ln8/h0;-><init>(Ljava/lang/String;)V

    sput-object v0, Li8/y1;->d:Ln8/h0;

    new-instance v0, Ln8/h0;

    const-string v1, "SEALED"

    invoke-direct {v0, v1}, Ln8/h0;-><init>(Ljava/lang/String;)V

    sput-object v0, Li8/y1;->e:Ln8/h0;

    new-instance v0, Li8/z0;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Li8/z0;-><init>(Z)V

    sput-object v0, Li8/y1;->f:Li8/z0;

    new-instance v0, Li8/z0;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Li8/z0;-><init>(Z)V

    sput-object v0, Li8/y1;->g:Li8/z0;

    return-void
.end method

.method public static final synthetic a()Ln8/h0;
    .locals 1

    sget-object v0, Li8/y1;->a:Ln8/h0;

    return-object v0
.end method

.method public static final synthetic b()Ln8/h0;
    .locals 1

    sget-object v0, Li8/y1;->c:Ln8/h0;

    return-object v0
.end method

.method public static final synthetic c()Li8/z0;
    .locals 1

    sget-object v0, Li8/y1;->g:Li8/z0;

    return-object v0
.end method

.method public static final synthetic d()Li8/z0;
    .locals 1

    sget-object v0, Li8/y1;->f:Li8/z0;

    return-object v0
.end method

.method public static final synthetic e()Ln8/h0;
    .locals 1

    sget-object v0, Li8/y1;->e:Ln8/h0;

    return-object v0
.end method

.method public static final synthetic f()Ln8/h0;
    .locals 1

    sget-object v0, Li8/y1;->d:Ln8/h0;

    return-object v0
.end method

.method public static final g(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    instance-of v0, p0, Li8/l1;

    if-eqz v0, :cond_0

    new-instance v0, Li8/m1;

    check-cast p0, Li8/l1;

    invoke-direct {v0, p0}, Li8/m1;-><init>(Li8/l1;)V

    move-object p0, v0

    :cond_0
    return-object p0
.end method

.method public static final h(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    instance-of v0, p0, Li8/m1;

    if-eqz v0, :cond_0

    move-object v0, p0

    check-cast v0, Li8/m1;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_2

    iget-object v0, v0, Li8/m1;->a:Li8/l1;

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    move-object p0, v0

    :cond_2
    :goto_1
    return-object p0
.end method

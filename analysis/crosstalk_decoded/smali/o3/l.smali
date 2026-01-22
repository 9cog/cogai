.class final synthetic Lo3/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements La3/i;


# static fields
.field static final synthetic a:Lo3/l;


# direct methods
.method public static synthetic constructor <clinit>()V
    .locals 1

    new-instance v0, Lo3/l;

    invoke-direct {v0}, Lo3/l;-><init>()V

    sput-object v0, Lo3/l;->a:Lo3/l;

    return-void
.end method

.method private synthetic constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final synthetic accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1

    check-cast p2, Lw3/m;

    check-cast p1, Lo3/e0;

    new-instance v0, Lt3/d$a;

    invoke-direct {v0}, Lt3/d$a;-><init>()V

    invoke-virtual {v0}, Lt3/d$a;->a()Lt3/d;

    move-result-object v0

    invoke-virtual {p1, v0, p2}, Lo3/e0;->k0(Lt3/d;Lw3/m;)V

    return-void
.end method

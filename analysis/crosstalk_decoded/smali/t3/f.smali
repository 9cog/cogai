.class public Lt3/f;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lz2/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz2/a<",
            "Lz2/a$d$c;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final b:Lt3/a;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final c:Lt3/c;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final d:Lt3/k;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, Lo3/i;->l:Lz2/a;

    sput-object v0, Lt3/f;->a:Lz2/a;

    new-instance v0, Lo3/e;

    invoke-direct {v0}, Lo3/e;-><init>()V

    sput-object v0, Lt3/f;->b:Lt3/a;

    new-instance v0, Lo3/p;

    invoke-direct {v0}, Lo3/p;-><init>()V

    sput-object v0, Lt3/f;->c:Lt3/c;

    new-instance v0, Lo3/q;

    invoke-direct {v0}, Lo3/q;-><init>()V

    sput-object v0, Lt3/f;->d:Lt3/k;

    return-void
.end method

.method public static a(Landroid/content/Context;)Lt3/b;
    .locals 1

    new-instance v0, Lo3/i;

    invoke-direct {v0, p0}, Lo3/i;-><init>(Landroid/content/Context;)V

    return-object v0
.end method

.method public static b(Landroid/content/Context;)Lt3/l;
    .locals 1

    new-instance v0, Lo3/s;

    invoke-direct {v0, p0}, Lo3/s;-><init>(Landroid/content/Context;)V

    return-object v0
.end method

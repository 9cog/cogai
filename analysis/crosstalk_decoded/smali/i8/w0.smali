.class public final Li8/w0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Li8/w0;

.field private static final b:Li8/g0;

.field private static final c:Li8/g0;

.field private static final d:Li8/g0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Li8/w0;

    invoke-direct {v0}, Li8/w0;-><init>()V

    sput-object v0, Li8/w0;->a:Li8/w0;

    sget-object v0, Lp8/c;->m:Lp8/c;

    sput-object v0, Li8/w0;->b:Li8/g0;

    sget-object v0, Li8/l2;->g:Li8/l2;

    sput-object v0, Li8/w0;->c:Li8/g0;

    sget-object v0, Lp8/b;->h:Lp8/b;

    sput-object v0, Li8/w0;->d:Li8/g0;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final a()Li8/g0;
    .locals 1

    sget-object v0, Li8/w0;->b:Li8/g0;

    return-object v0
.end method

.method public static final b()Li8/g0;
    .locals 1

    sget-object v0, Li8/w0;->d:Li8/g0;

    return-object v0
.end method

.method public static final c()Li8/a2;
    .locals 1

    sget-object v0, Ln8/w;->c:Li8/a2;

    return-object v0
.end method

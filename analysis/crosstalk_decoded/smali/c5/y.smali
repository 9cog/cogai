.class final synthetic Lc5/y;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lj5/b;


# static fields
.field private static final a:Lc5/y;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc5/y;

    invoke-direct {v0}, Lc5/y;-><init>()V

    sput-object v0, Lc5/y;->a:Lc5/y;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a()Lj5/b;
    .locals 1

    sget-object v0, Lc5/y;->a:Lc5/y;

    return-object v0
.end method


# virtual methods
.method public get()Ljava/lang/Object;
    .locals 1

    invoke-static {}, Lc5/z;->c()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

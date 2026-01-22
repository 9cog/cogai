.class public final Lg/d$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lg/d$f;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lg/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# static fields
.field public static final a:Lg/d$c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lg/d$c;

    invoke-direct {v0}, Lg/d$c;-><init>()V

    sput-object v0, Lg/d$c;->a:Lg/d$c;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

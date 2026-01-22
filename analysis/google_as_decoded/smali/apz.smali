.class public interface abstract Lapz;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Lapy;

.field public static final b:Lapx;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lapy;

    .line 2
    .line 3
    invoke-direct {v0}, Lapy;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lapz;->a:Lapy;

    .line 7
    .line 8
    new-instance v0, Lapx;

    .line 9
    .line 10
    invoke-direct {v0}, Lapx;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lapz;->b:Lapx;

    .line 14
    .line 15
    return-void
    .line 16
    .line 17
    .line 18
.end method

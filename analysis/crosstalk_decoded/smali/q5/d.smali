.class public final Lq5/d;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Z

.field public static final b:Ln5/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ln5/d<",
            "+",
            "Ljava/util/Date;",
            ">;"
        }
    .end annotation
.end field

.field public static final c:Ln5/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ln5/d<",
            "+",
            "Ljava/util/Date;",
            ">;"
        }
    .end annotation
.end field

.field public static final d:Lk5/x;

.field public static final e:Lk5/x;

.field public static final f:Lk5/x;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    :try_start_0
    const-string v0, "java.sql.Date"

    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    const/4 v0, 0x1

    goto :goto_0

    :catch_0
    const/4 v0, 0x0

    :goto_0
    sput-boolean v0, Lq5/d;->a:Z

    if-eqz v0, :cond_0

    new-instance v0, Lq5/d$a;

    const-class v1, Ljava/sql/Date;

    invoke-direct {v0, v1}, Lq5/d$a;-><init>(Ljava/lang/Class;)V

    sput-object v0, Lq5/d;->b:Ln5/d;

    new-instance v0, Lq5/d$b;

    const-class v1, Ljava/sql/Timestamp;

    invoke-direct {v0, v1}, Lq5/d$b;-><init>(Ljava/lang/Class;)V

    sput-object v0, Lq5/d;->c:Ln5/d;

    sget-object v0, Lq5/a;->b:Lk5/x;

    sput-object v0, Lq5/d;->d:Lk5/x;

    sget-object v0, Lq5/b;->b:Lk5/x;

    sput-object v0, Lq5/d;->e:Lk5/x;

    sget-object v0, Lq5/c;->b:Lk5/x;

    goto :goto_1

    :cond_0
    const/4 v0, 0x0

    sput-object v0, Lq5/d;->b:Ln5/d;

    sput-object v0, Lq5/d;->c:Ln5/d;

    sput-object v0, Lq5/d;->d:Lk5/x;

    sput-object v0, Lq5/d;->e:Lk5/x;

    :goto_1
    sput-object v0, Lq5/d;->f:Lk5/x;

    return-void
.end method

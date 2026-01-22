.class final enum Lio/flutter/view/f$i;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/flutter/view/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4018
    name = "i"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lio/flutter/view/f$i;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lio/flutter/view/f$i;

.field public static final enum HAS_CHECKED_STATE:Lio/flutter/view/f$i;

.field public static final enum HAS_ENABLED_STATE:Lio/flutter/view/f$i;

.field public static final enum HAS_EXPANDED_STATE:Lio/flutter/view/f$i;

.field public static final enum HAS_IMPLICIT_SCROLLING:Lio/flutter/view/f$i;

.field public static final enum HAS_TOGGLED_STATE:Lio/flutter/view/f$i;

.field public static final enum IS_BUTTON:Lio/flutter/view/f$i;

.field public static final enum IS_CHECKED:Lio/flutter/view/f$i;

.field public static final enum IS_CHECK_STATE_MIXED:Lio/flutter/view/f$i;

.field public static final enum IS_ENABLED:Lio/flutter/view/f$i;

.field public static final enum IS_EXPANDED:Lio/flutter/view/f$i;

.field public static final enum IS_FOCUSABLE:Lio/flutter/view/f$i;

.field public static final enum IS_FOCUSED:Lio/flutter/view/f$i;

.field public static final enum IS_HEADER:Lio/flutter/view/f$i;

.field public static final enum IS_HIDDEN:Lio/flutter/view/f$i;

.field public static final enum IS_IMAGE:Lio/flutter/view/f$i;

.field public static final enum IS_IN_MUTUALLY_EXCLUSIVE_GROUP:Lio/flutter/view/f$i;

.field public static final enum IS_KEYBOARD_KEY:Lio/flutter/view/f$i;

.field public static final enum IS_LINK:Lio/flutter/view/f$i;

.field public static final enum IS_LIVE_REGION:Lio/flutter/view/f$i;

.field public static final enum IS_MULTILINE:Lio/flutter/view/f$i;

.field public static final enum IS_OBSCURED:Lio/flutter/view/f$i;

.field public static final enum IS_READ_ONLY:Lio/flutter/view/f$i;

.field public static final enum IS_SELECTED:Lio/flutter/view/f$i;

.field public static final enum IS_SLIDER:Lio/flutter/view/f$i;

.field public static final enum IS_TEXT_FIELD:Lio/flutter/view/f$i;

.field public static final enum IS_TOGGLED:Lio/flutter/view/f$i;

.field public static final enum NAMES_ROUTE:Lio/flutter/view/f$i;

.field public static final enum SCOPES_ROUTE:Lio/flutter/view/f$i;


# instance fields
.field final value:I


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, Lio/flutter/view/f$i;

    const-string v1, "HAS_CHECKED_STATE"

    const/4 v2, 0x0

    const/4 v3, 0x1

    invoke-direct {v0, v1, v2, v3}, Lio/flutter/view/f$i;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/view/f$i;->HAS_CHECKED_STATE:Lio/flutter/view/f$i;

    new-instance v0, Lio/flutter/view/f$i;

    const-string v1, "IS_CHECKED"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v3, v2}, Lio/flutter/view/f$i;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/view/f$i;->IS_CHECKED:Lio/flutter/view/f$i;

    new-instance v0, Lio/flutter/view/f$i;

    const-string v1, "IS_SELECTED"

    const/4 v3, 0x4

    invoke-direct {v0, v1, v2, v3}, Lio/flutter/view/f$i;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/view/f$i;->IS_SELECTED:Lio/flutter/view/f$i;

    new-instance v0, Lio/flutter/view/f$i;

    const-string v1, "IS_BUTTON"

    const/4 v2, 0x3

    const/16 v4, 0x8

    invoke-direct {v0, v1, v2, v4}, Lio/flutter/view/f$i;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/view/f$i;->IS_BUTTON:Lio/flutter/view/f$i;

    new-instance v0, Lio/flutter/view/f$i;

    const-string v1, "IS_TEXT_FIELD"

    const/16 v2, 0x10

    invoke-direct {v0, v1, v3, v2}, Lio/flutter/view/f$i;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/view/f$i;->IS_TEXT_FIELD:Lio/flutter/view/f$i;

    new-instance v0, Lio/flutter/view/f$i;

    const-string v1, "IS_FOCUSED"

    const/4 v3, 0x5

    const/16 v5, 0x20

    invoke-direct {v0, v1, v3, v5}, Lio/flutter/view/f$i;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/view/f$i;->IS_FOCUSED:Lio/flutter/view/f$i;

    new-instance v0, Lio/flutter/view/f$i;

    const-string v1, "HAS_ENABLED_STATE"

    const/4 v3, 0x6

    const/16 v5, 0x40

    invoke-direct {v0, v1, v3, v5}, Lio/flutter/view/f$i;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/view/f$i;->HAS_ENABLED_STATE:Lio/flutter/view/f$i;

    new-instance v0, Lio/flutter/view/f$i;

    const-string v1, "IS_ENABLED"

    const/4 v3, 0x7

    const/16 v5, 0x80

    invoke-direct {v0, v1, v3, v5}, Lio/flutter/view/f$i;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/view/f$i;->IS_ENABLED:Lio/flutter/view/f$i;

    new-instance v0, Lio/flutter/view/f$i;

    const-string v1, "IS_IN_MUTUALLY_EXCLUSIVE_GROUP"

    const/16 v3, 0x100

    invoke-direct {v0, v1, v4, v3}, Lio/flutter/view/f$i;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/view/f$i;->IS_IN_MUTUALLY_EXCLUSIVE_GROUP:Lio/flutter/view/f$i;

    new-instance v0, Lio/flutter/view/f$i;

    const-string v1, "IS_HEADER"

    const/16 v3, 0x9

    const/16 v4, 0x200

    invoke-direct {v0, v1, v3, v4}, Lio/flutter/view/f$i;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/view/f$i;->IS_HEADER:Lio/flutter/view/f$i;

    new-instance v0, Lio/flutter/view/f$i;

    const-string v1, "IS_OBSCURED"

    const/16 v3, 0xa

    const/16 v4, 0x400

    invoke-direct {v0, v1, v3, v4}, Lio/flutter/view/f$i;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/view/f$i;->IS_OBSCURED:Lio/flutter/view/f$i;

    new-instance v0, Lio/flutter/view/f$i;

    const-string v1, "SCOPES_ROUTE"

    const/16 v3, 0xb

    const/16 v4, 0x800

    invoke-direct {v0, v1, v3, v4}, Lio/flutter/view/f$i;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/view/f$i;->SCOPES_ROUTE:Lio/flutter/view/f$i;

    new-instance v0, Lio/flutter/view/f$i;

    const-string v1, "NAMES_ROUTE"

    const/16 v3, 0xc

    const/16 v4, 0x1000

    invoke-direct {v0, v1, v3, v4}, Lio/flutter/view/f$i;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/view/f$i;->NAMES_ROUTE:Lio/flutter/view/f$i;

    new-instance v0, Lio/flutter/view/f$i;

    const-string v1, "IS_HIDDEN"

    const/16 v3, 0xd

    const/16 v4, 0x2000

    invoke-direct {v0, v1, v3, v4}, Lio/flutter/view/f$i;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/view/f$i;->IS_HIDDEN:Lio/flutter/view/f$i;

    new-instance v0, Lio/flutter/view/f$i;

    const-string v1, "IS_IMAGE"

    const/16 v3, 0xe

    const/16 v4, 0x4000

    invoke-direct {v0, v1, v3, v4}, Lio/flutter/view/f$i;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/view/f$i;->IS_IMAGE:Lio/flutter/view/f$i;

    new-instance v0, Lio/flutter/view/f$i;

    const-string v1, "IS_LIVE_REGION"

    const/16 v3, 0xf

    const v4, 0x8000

    invoke-direct {v0, v1, v3, v4}, Lio/flutter/view/f$i;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/view/f$i;->IS_LIVE_REGION:Lio/flutter/view/f$i;

    new-instance v0, Lio/flutter/view/f$i;

    const-string v1, "HAS_TOGGLED_STATE"

    const/high16 v3, 0x10000

    invoke-direct {v0, v1, v2, v3}, Lio/flutter/view/f$i;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/view/f$i;->HAS_TOGGLED_STATE:Lio/flutter/view/f$i;

    new-instance v0, Lio/flutter/view/f$i;

    const-string v1, "IS_TOGGLED"

    const/16 v2, 0x11

    const/high16 v3, 0x20000

    invoke-direct {v0, v1, v2, v3}, Lio/flutter/view/f$i;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/view/f$i;->IS_TOGGLED:Lio/flutter/view/f$i;

    new-instance v0, Lio/flutter/view/f$i;

    const-string v1, "HAS_IMPLICIT_SCROLLING"

    const/16 v2, 0x12

    const/high16 v3, 0x40000

    invoke-direct {v0, v1, v2, v3}, Lio/flutter/view/f$i;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/view/f$i;->HAS_IMPLICIT_SCROLLING:Lio/flutter/view/f$i;

    new-instance v0, Lio/flutter/view/f$i;

    const-string v1, "IS_MULTILINE"

    const/16 v2, 0x13

    const/high16 v3, 0x80000

    invoke-direct {v0, v1, v2, v3}, Lio/flutter/view/f$i;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/view/f$i;->IS_MULTILINE:Lio/flutter/view/f$i;

    new-instance v0, Lio/flutter/view/f$i;

    const-string v1, "IS_READ_ONLY"

    const/16 v2, 0x14

    const/high16 v3, 0x100000

    invoke-direct {v0, v1, v2, v3}, Lio/flutter/view/f$i;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/view/f$i;->IS_READ_ONLY:Lio/flutter/view/f$i;

    new-instance v0, Lio/flutter/view/f$i;

    const-string v1, "IS_FOCUSABLE"

    const/16 v2, 0x15

    const/high16 v3, 0x200000

    invoke-direct {v0, v1, v2, v3}, Lio/flutter/view/f$i;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/view/f$i;->IS_FOCUSABLE:Lio/flutter/view/f$i;

    new-instance v0, Lio/flutter/view/f$i;

    const-string v1, "IS_LINK"

    const/16 v2, 0x16

    const/high16 v3, 0x400000

    invoke-direct {v0, v1, v2, v3}, Lio/flutter/view/f$i;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/view/f$i;->IS_LINK:Lio/flutter/view/f$i;

    new-instance v0, Lio/flutter/view/f$i;

    const-string v1, "IS_SLIDER"

    const/16 v2, 0x17

    const/high16 v3, 0x800000

    invoke-direct {v0, v1, v2, v3}, Lio/flutter/view/f$i;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/view/f$i;->IS_SLIDER:Lio/flutter/view/f$i;

    new-instance v0, Lio/flutter/view/f$i;

    const-string v1, "IS_KEYBOARD_KEY"

    const/16 v2, 0x18

    const/high16 v3, 0x1000000

    invoke-direct {v0, v1, v2, v3}, Lio/flutter/view/f$i;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/view/f$i;->IS_KEYBOARD_KEY:Lio/flutter/view/f$i;

    new-instance v0, Lio/flutter/view/f$i;

    const-string v1, "IS_CHECK_STATE_MIXED"

    const/16 v2, 0x19

    const/high16 v3, 0x2000000

    invoke-direct {v0, v1, v2, v3}, Lio/flutter/view/f$i;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/view/f$i;->IS_CHECK_STATE_MIXED:Lio/flutter/view/f$i;

    new-instance v0, Lio/flutter/view/f$i;

    const-string v1, "HAS_EXPANDED_STATE"

    const/16 v2, 0x1a

    const/high16 v3, 0x4000000

    invoke-direct {v0, v1, v2, v3}, Lio/flutter/view/f$i;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/view/f$i;->HAS_EXPANDED_STATE:Lio/flutter/view/f$i;

    new-instance v0, Lio/flutter/view/f$i;

    const-string v1, "IS_EXPANDED"

    const/16 v2, 0x1b

    const/high16 v3, 0x8000000

    invoke-direct {v0, v1, v2, v3}, Lio/flutter/view/f$i;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lio/flutter/view/f$i;->IS_EXPANDED:Lio/flutter/view/f$i;

    invoke-static {}, Lio/flutter/view/f$i;->g()[Lio/flutter/view/f$i;

    move-result-object v0

    sput-object v0, Lio/flutter/view/f$i;->$VALUES:[Lio/flutter/view/f$i;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, Lio/flutter/view/f$i;->value:I

    return-void
.end method

.method private static synthetic g()[Lio/flutter/view/f$i;
    .locals 3

    const/16 v0, 0x1c

    new-array v0, v0, [Lio/flutter/view/f$i;

    sget-object v1, Lio/flutter/view/f$i;->HAS_CHECKED_STATE:Lio/flutter/view/f$i;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    sget-object v1, Lio/flutter/view/f$i;->IS_CHECKED:Lio/flutter/view/f$i;

    const/4 v2, 0x1

    aput-object v1, v0, v2

    sget-object v1, Lio/flutter/view/f$i;->IS_SELECTED:Lio/flutter/view/f$i;

    const/4 v2, 0x2

    aput-object v1, v0, v2

    sget-object v1, Lio/flutter/view/f$i;->IS_BUTTON:Lio/flutter/view/f$i;

    const/4 v2, 0x3

    aput-object v1, v0, v2

    sget-object v1, Lio/flutter/view/f$i;->IS_TEXT_FIELD:Lio/flutter/view/f$i;

    const/4 v2, 0x4

    aput-object v1, v0, v2

    sget-object v1, Lio/flutter/view/f$i;->IS_FOCUSED:Lio/flutter/view/f$i;

    const/4 v2, 0x5

    aput-object v1, v0, v2

    sget-object v1, Lio/flutter/view/f$i;->HAS_ENABLED_STATE:Lio/flutter/view/f$i;

    const/4 v2, 0x6

    aput-object v1, v0, v2

    sget-object v1, Lio/flutter/view/f$i;->IS_ENABLED:Lio/flutter/view/f$i;

    const/4 v2, 0x7

    aput-object v1, v0, v2

    sget-object v1, Lio/flutter/view/f$i;->IS_IN_MUTUALLY_EXCLUSIVE_GROUP:Lio/flutter/view/f$i;

    const/16 v2, 0x8

    aput-object v1, v0, v2

    sget-object v1, Lio/flutter/view/f$i;->IS_HEADER:Lio/flutter/view/f$i;

    const/16 v2, 0x9

    aput-object v1, v0, v2

    sget-object v1, Lio/flutter/view/f$i;->IS_OBSCURED:Lio/flutter/view/f$i;

    const/16 v2, 0xa

    aput-object v1, v0, v2

    sget-object v1, Lio/flutter/view/f$i;->SCOPES_ROUTE:Lio/flutter/view/f$i;

    const/16 v2, 0xb

    aput-object v1, v0, v2

    sget-object v1, Lio/flutter/view/f$i;->NAMES_ROUTE:Lio/flutter/view/f$i;

    const/16 v2, 0xc

    aput-object v1, v0, v2

    sget-object v1, Lio/flutter/view/f$i;->IS_HIDDEN:Lio/flutter/view/f$i;

    const/16 v2, 0xd

    aput-object v1, v0, v2

    sget-object v1, Lio/flutter/view/f$i;->IS_IMAGE:Lio/flutter/view/f$i;

    const/16 v2, 0xe

    aput-object v1, v0, v2

    sget-object v1, Lio/flutter/view/f$i;->IS_LIVE_REGION:Lio/flutter/view/f$i;

    const/16 v2, 0xf

    aput-object v1, v0, v2

    sget-object v1, Lio/flutter/view/f$i;->HAS_TOGGLED_STATE:Lio/flutter/view/f$i;

    const/16 v2, 0x10

    aput-object v1, v0, v2

    sget-object v1, Lio/flutter/view/f$i;->IS_TOGGLED:Lio/flutter/view/f$i;

    const/16 v2, 0x11

    aput-object v1, v0, v2

    sget-object v1, Lio/flutter/view/f$i;->HAS_IMPLICIT_SCROLLING:Lio/flutter/view/f$i;

    const/16 v2, 0x12

    aput-object v1, v0, v2

    sget-object v1, Lio/flutter/view/f$i;->IS_MULTILINE:Lio/flutter/view/f$i;

    const/16 v2, 0x13

    aput-object v1, v0, v2

    sget-object v1, Lio/flutter/view/f$i;->IS_READ_ONLY:Lio/flutter/view/f$i;

    const/16 v2, 0x14

    aput-object v1, v0, v2

    sget-object v1, Lio/flutter/view/f$i;->IS_FOCUSABLE:Lio/flutter/view/f$i;

    const/16 v2, 0x15

    aput-object v1, v0, v2

    sget-object v1, Lio/flutter/view/f$i;->IS_LINK:Lio/flutter/view/f$i;

    const/16 v2, 0x16

    aput-object v1, v0, v2

    sget-object v1, Lio/flutter/view/f$i;->IS_SLIDER:Lio/flutter/view/f$i;

    const/16 v2, 0x17

    aput-object v1, v0, v2

    sget-object v1, Lio/flutter/view/f$i;->IS_KEYBOARD_KEY:Lio/flutter/view/f$i;

    const/16 v2, 0x18

    aput-object v1, v0, v2

    sget-object v1, Lio/flutter/view/f$i;->IS_CHECK_STATE_MIXED:Lio/flutter/view/f$i;

    const/16 v2, 0x19

    aput-object v1, v0, v2

    sget-object v1, Lio/flutter/view/f$i;->HAS_EXPANDED_STATE:Lio/flutter/view/f$i;

    const/16 v2, 0x1a

    aput-object v1, v0, v2

    sget-object v1, Lio/flutter/view/f$i;->IS_EXPANDED:Lio/flutter/view/f$i;

    const/16 v2, 0x1b

    aput-object v1, v0, v2

    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lio/flutter/view/f$i;
    .locals 1

    const-class v0, Lio/flutter/view/f$i;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lio/flutter/view/f$i;

    return-object p0
.end method

.method public static values()[Lio/flutter/view/f$i;
    .locals 1

    sget-object v0, Lio/flutter/view/f$i;->$VALUES:[Lio/flutter/view/f$i;

    invoke-virtual {v0}, [Lio/flutter/view/f$i;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lio/flutter/view/f$i;

    return-object v0
.end method
